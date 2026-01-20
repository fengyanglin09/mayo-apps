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

      out.push({ field, value: String(value) });
    }
  }

  return out;
}


export function toApiSorts(event?: TableLazyLoadEvent | null, defaultSort?: Sort): Sort[] {


  if (!event) {
    return defaultSort? [defaultSort] : [];
  }

  // Multi-sort support (future-proof)
  if (event.multiSortMeta?.length) {
    return event.multiSortMeta.map(m => ({
      sortBy: m.field,
      sortOrder: m.order === -1 ? 'desc' : 'asc'
    }));
  }

  // Single sort
  if (event.sortField) {
    return [{
      sortBy: event.sortField as string,
      sortOrder: event.sortOrder === -1 ? 'desc' : 'asc'
    }];
  }

  return defaultSort? [defaultSort] : [];
}
