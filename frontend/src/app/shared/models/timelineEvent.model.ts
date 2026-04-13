export interface TimeLineResponse<T> {
  rawItems: T[];
  timeLineItems: TimelineEvent[];
  meta: Meta;
}

export interface Meta {
  totalItemCount: number;
}

export interface TimelineEvent {
  id: number;
  title: string;
  description: string;
  eventTime: string;
  user: string;
  type: string;
}

export interface TimelineLazyEvent {
  first?: number;
  last?: number;
  count?: number;
}
