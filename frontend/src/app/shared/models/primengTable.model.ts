export const booleanFilterOptions = [
  { label: 'True', value: 1 },
  { label: 'False', value: 0 }
];

export type FilterType = 'text' | 'numeric' | 'date' | 'boolean' | 'select';

export interface ColumnHeader {
  id: number;
  field: string;
  header: string;
  sortable: boolean;
  filterable: boolean;
  filterType?: FilterType;
}
