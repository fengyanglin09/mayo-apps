
//used to divide controls into several different sections
export interface ReactiveFormSectionConfig {
  key: string;
  label: string;
}

export type ReactiveFormControlTypes = 'text' | 'select' | 'date' | 'number' | 'calendar' | 'checkbox' | 'array'

export interface ReactiveFormFieldConfig {
  name: string;
  label: string;
  type: ReactiveFormControlTypes;
  required?: boolean;
  readonly?: boolean;
  sectionKey?: string;
  options?: { value?: string; label: string }[]; // For select fields
  controls?: {type: ReactiveFormControlTypes, label: string, name: string, required?: boolean}[];// for array fields
}
