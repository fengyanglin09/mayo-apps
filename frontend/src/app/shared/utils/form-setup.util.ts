import { FormBuilder, FormGroup, FormControl, FormArray, AbstractControl, Validators } from '@angular/forms';

//used to divide controls into several different sections
export interface ReactiveFormSectionConfig {
  key: string;
  label: string;
}

export type ReactiveFormControlTypes = 'text' | 'textarea' | 'select' | 'date' | 'number' | 'calendar' | 'checkbox' | 'array'

export interface ReactiveFormFieldConfig {
  name: string;
  label: string;
  type: ReactiveFormControlTypes;
  required?: boolean;
  readonly?: boolean;
  disabled?: boolean;
  sectionKey?: string;
  trackReturnKey?: boolean;
  options?: { value?: any; label: string }[]; // For select fields
  controls?: ReactiveFormFieldConfig[];// for array fields
}

export interface BuildFormResult {
  form: FormGroup;
  groupedFields: Record<string, ReactiveFormFieldConfig[]>;
}

export function getFieldByName(fields: ReactiveFormFieldConfig[], fieldName: string): ReactiveFormFieldConfig | undefined {
  return fields.find(f => f.name === fieldName);
}

export function setFieldOptions(fields: ReactiveFormFieldConfig[], name: string, options: {label: string; value: any}[]): void {
  const field = getFieldByName(fields, name);
  if (field) {

    field.options = options;
  }
}

export function convertDateFields<T extends Record<string, any>>(
  obj: T, dateFields: (keyof T)[]
): T {
  const result = {...obj}

  for(const field of dateFields) {
    const value = result[field];
    if (value){
      result[field] = new Date(value) as T[keyof T]
    }
  }

  return result;
}


export function buildFormGroupFromFields(
  fields: ReactiveFormFieldConfig[],
  fb: FormBuilder
): BuildFormResult {
  const group: Record<string, any> = {};
  const groupedFields: Record<string, ReactiveFormFieldConfig[]> = {};

  fields.forEach(field => {
    if (field.type === 'array') {
      group[field.name] = fb.array([createArrayItemGroupForField(field, fb)]);
    } else {
      group[field.name] = field.required
        ? (field.disabled ? [{ value: null, disabled: true }, Validators.required] : [null, Validators.required])
        : (field.disabled ? [{ value: null, disabled: true }] : [null]);
    }

    // normalize grouping key so we don't use the literal 'undefined' as a map key
    const key = field.sectionKey ?? 'default';
    if (!groupedFields[key]) {
      groupedFields[key] = [];
    }
    groupedFields[key].push(field);
  });

  return { form: fb.group(group), groupedFields };
}

export function createArrayItemGroupForField(field: any, fb: FormBuilder): FormGroup {
  const itemGroup: Record<string, any> = {};

  (field.controls || []).forEach((control: any) => {
    itemGroup[control.name] = control.required
      ? [null, Validators.required]
      : [null];
  });

  return fb.group(itemGroup);
}




/**
 * Safely get a control (any AbstractControl) by name/path from a FormGroup.
 * Uses FormGroup.get under the hood and returns null if not found.
 */
export function getControl(form: FormGroup, fieldName: string): AbstractControl | null {
  return form.get(fieldName) || null;
}

/**
 * Get a FormControl by name/path from a FormGroup. Returns null if not present or not a FormControl.
 */
export function getFormControl(form: FormGroup, fieldName: string): FormControl | null {
  const c = getControl(form, fieldName);
  return c instanceof FormControl ? c : null;
}

/**
 * Get a FormArray by name/path from a FormGroup. Returns null if not present or not a FormArray.
 */
export function getFormArray(form: FormGroup, fieldName: string): FormArray | null {
  const c = getControl(form, fieldName);
  return c instanceof FormArray ? c : null;
}

/**
 * Get a nested FormGroup by name/path from a FormGroup. Returns null if not present or not a FormGroup.
 */
export function getFormGroup(form: FormGroup, fieldName: string): FormGroup | null {
  const c = getControl(form, fieldName);
  return c instanceof FormGroup ? c : null;
}

/**
 * Add a new item to a FormArray identified by the given field's name.
 * Returns the FormArray after the push, or null if the target is missing or not an array.
 */
export function addArrayItem(form: FormGroup, field: ReactiveFormFieldConfig, fb: FormBuilder): FormArray | null {
  const arr = getFormArray(form, field.name);
  if (!arr) {
    return null;
  }
  arr.push(createArrayItemGroupForField(field, fb));
  return arr;
}

/**
 * Remove an item at index from a FormArray with the provided name.
 * Returns true if removed, false if array not found or index out of range.
 */
export function removeArrayItem(form: FormGroup, arrayName: string, index: number): boolean {
  const arr = getFormArray(form, arrayName);
  if (!arr) return false;
  if (index <= 0 || index >= arr.length) return false;
  arr.removeAt(index);
  return true;
}


/** Get the value of a control (null-safe) */
export function getControlValue(form: FormGroup, fieldName: string): any {
  const c = getControl(form, fieldName);
  return c ? c.value : null;
}

/** Set the value of a control if present; returns true if set */
export function setControlValue(
  form: FormGroup,
  fieldName: string,
  value: any,
  options: { emitEvent?: boolean; onlySelf?: boolean } = {}
): boolean {
  const c = getControl(form, fieldName);
  if (!c) return false;
  c.setValue(value, options);
  return true;
}

/** Recursively mark all controls as touched (useful before validation) */
export function markAllControlsAsTouched(control: AbstractControl): void {
  control.markAsTouched();
  if (control instanceof FormGroup) {
    Object.values(control.controls).forEach(c => markAllControlsAsTouched(c));
  } else if (control instanceof FormArray) {
    control.controls.forEach(c => markAllControlsAsTouched(c));
  }
}

/** Mark all and return overall validity */
export function validateAll(form: FormGroup): boolean {
  markAllControlsAsTouched(form);
  return form.valid;
}

/** Returns true if the field is invalid and has been touched/dirty */
export function isFieldInvalid(form: FormGroup, fieldName: string): boolean {
  const c = getControl(form, fieldName);
  return !!(c && c.invalid && (c.touched || c.dirty));
}

/** Return readable error messages for a field. Accepts an optional custom map of handlers. */
export function getFieldErrorMessages(
  form: FormGroup,
  fieldName: string,
  map?: Record<string, (err: any) => string>
): string[] {
  const c = getControl(form, fieldName);
  if (!c || !c.errors) return [];
  return Object.entries(c.errors).map(([key, val]) => {
    if (map && map[key]) return map[key](val);
    switch (key) {
      case 'required':
        return 'This field is required.';
      case 'maxlength':
        return `Maximum length is ${(<any>val).requiredLength}.`;
      case 'minlength':
        return `Minimum length is ${(<any>val).requiredLength}.`;
      case 'pattern':
        return 'Invalid format.';
      default:
        return key;
    }
  });
}

/** Insert an array item at index using field definition */
export function insertArrayItem(
  form: FormGroup,
  arrayName: string,
  index: number,
  field: ReactiveFormFieldConfig,
  fb: FormBuilder
): FormArray | null {
  const arr = getFormArray(form, arrayName);
  if (!arr) return null;
  arr.insert(index, createArrayItemGroupForField(field, fb));
  return arr;
}

/** Move an item within a FormArray */
export function moveArrayItem(form: FormGroup, arrayName: string, fromIndex: number, toIndex: number): boolean {
  const arr = getFormArray(form, arrayName);
  if (!arr) return false;
  const len = arr.length;
  if (fromIndex < 0 || fromIndex >= len || toIndex < 0 || toIndex >= len) return false;
  const ctrl = arr.at(fromIndex);
  arr.removeAt(fromIndex);
  arr.insert(toIndex, ctrl);
  return true;
}

/** Clear all items in a FormArray */
export function clearArray(form: FormGroup, arrayName: string): boolean {
  const arr = getFormArray(form, arrayName);
  if (!arr) return false;
  while (arr.length) arr.removeAt(0);
  return true;
}

/** Serialize form to plain object; include disabled controls if requested */
export function serializeForm(form: FormGroup, options?: { includeDisabled?: boolean }): any {
  if (options && options.includeDisabled && typeof (form as any).getRawValue === 'function') {
    return (form as any).getRawValue();
  }
  return form.value;
}


