export interface PageRequest {
  page: number;          // 0-based
  size: number;
  sorts: Sort[];
  filters: Filter[];
}

export interface Sort {
  sortBy: string;
  sortOrder: 'ASC' | 'DESC';
}

export type Condition =
  | 'STARTS_WITH'
  | 'CONTAINS'
  | 'NOT_CONTAINS'
  | 'ENDS_WITH'
  | 'EQUALS'
  | 'NOT_EQUALS'
  | 'BEFORE'
  | 'AFTER'
  | 'BETWEEN'
  | 'ON_OR_BEFORE'
  | 'ON_OR_AFTER'
  | 'IN'
  | 'NOT_IN';

export type ValueType =
  | 'TEXT'
  | 'NUMERIC'
  | 'BOOLEAN'
  | 'DATES';

export interface Filter {
  field: string;
  value: string;
  valueTo?: string;
  values?: string[];
  valueType: ValueType;
  condition: Condition;
}


export function createPageRequest(
  req?: Partial<PageRequest>
): PageRequest {
  const page = req?.page != null && req.page >= 0 ? req.page : 0;
  const size = req?.size != null && req.size > 0 ? req.size : 25;

  const sorts: Sort[] = Array.isArray(req?.sorts)
    ? [...req!.sorts!]
    : [];

  const filters: Filter[] = Array.isArray(req?.filters)
    ? [...req!.filters!]
    : [];

  return {
    page,
    size,
    sorts,
    filters
  };
}
