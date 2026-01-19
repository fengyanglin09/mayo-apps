export interface PageMeta {
  page: number;         // 0-based
  size: number;
  totalItems: number;
  totalPages: number;
  hasNext: boolean;
  hasPrevious: boolean;
}

export interface PageResponse<T> {
  items: T[];
  meta: PageMeta;
}

export function createPageResponse<T>(
  items: T[],
  page: number,
  size: number,
  totalItems: number
): PageResponse<T> {
  const totalPages = size <= 0 ? 0 : Math.ceil(totalItems / size);
  const hasPrevious = page > 0;
  const hasNext = page + 1 < totalPages;

  return {
    items,
    meta: {
      page,
      size,
      totalItems,
      totalPages,
      hasNext,
      hasPrevious,
    },
  };
}
