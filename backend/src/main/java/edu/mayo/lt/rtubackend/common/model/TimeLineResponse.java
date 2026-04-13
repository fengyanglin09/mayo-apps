package edu.mayo.lt.rtubackend.common.model;

import java.util.List;

public record TimeLineResponse<T>(
  List<T> rawItems,
  List<TimelineEvent> timeLineItems,
  Meta meta
) {
    public record Meta(Long totalItemCount){}

    public record TimelineEvent(
            Long id,
            String title,
            String description,
            String eventTime,
            String user,
            String type
    ){}
}
