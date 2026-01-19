export interface PageRequest {
  page: number;          // 0-based
  size: number;
  sorts: Sort[];
  filters: Filter[];
}

export interface Sort {
  sortBy: string;
  sortOrder: 'asc' | 'desc';
}

export interface Filter {
  field: string;
  value: string;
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
