import {Filter, Sort} from '../models/pageRequest.model';
import {TableLazyLoadEvent} from 'primeng/table';


export function mergeFilters(defaults: Filter[], user: Filter[]): Filter[] {
  const map = new Map<string, Filter>();

  for (const f of defaults) map.set(f.field, f);
  for (const f of user) map.set(f.field, f); // user overrides

  return Array.from(map.values());
}


export function toApiFilters(event?: TableLazyLoadEvent | null): Filter[] {
  const out: Filter[] = [];

  // console.log('event.filters:', event?.filters);

  const f = event?.filters;
  if (!f) return out;

  for (const [field, meta] of Object.entries(f)) {
    if (!meta) continue;

    // meta can be a single object or an array (depending on filter mode)
    const metas = Array.isArray(meta) ? meta : [meta];

    for (const m of metas) {
      const value = (m as any)?.value;

      // ignore empty values (null/undefined/empty string)
      if (value === null || value === undefined) continue;
      if (typeof value === 'string' && value.trim() === '') continue;

      switch (getType(value)) {
        case 'string':
          out.push({
            field,
            value: String(value),
            valueType: 'TEXT',
            condition: 'CONTAINS'
          });
          break;
        case 'number':
          out.push({
            field,
            value: String(value),
            valueType: 'NUMERIC',
            condition: 'EQUALS'
          });
          break;
        case 'boolean':
          out.push({
            field,
            value: String(value),
            valueType: 'BOOLEAN',
            condition: 'EQUALS'
          });
          break;
        case 'date':
          out.push({
            field,
            value: String(value),
            valueType: 'DATES',
            condition: 'EQUALS'
          });
          break;
        default:
          // skip unknown types
      }

      // out.push({ field, value: String(value) });
    }
  }

  return out;
}

export function getType(value: unknown): 'string' | 'number' | 'boolean' | 'date' | 'unknown' {
  if (typeof value === 'string') return 'string';
  if (typeof value === 'number') return 'number';
  if (typeof value === 'boolean') return 'boolean';
  if (value instanceof Date) return 'date';
  return 'unknown';
}


export function toApiSorts(event?: TableLazyLoadEvent | null, defaultSort?: Sort): Sort[] {


  if (!event) {
    return defaultSort? [defaultSort] : [];
  }

  // Multi-sort support (future-proof)
  if (event.multiSortMeta?.length) {
    return event.multiSortMeta.map(m => ({
      sortBy: m.field,
      sortOrder: m.order === -1 ? 'DESC' : 'ASC'
    }));
  }

  // Single sort
  if (event.sortField) {
    return [{
      sortBy: event.sortField as string,
      sortOrder: event.sortOrder === -1 ? 'DESC' : 'ASC'
    }];
  }

  return defaultSort? [defaultSort] : [];
}
