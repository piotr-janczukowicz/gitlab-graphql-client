package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiUsageDataCodeSuggestionEventsFilter(
        @Nullable LocalDate startDate,
        @Nullable LocalDate endDate,
        @Nullable List<GitLabAiUsageEventType> events,
        @Nullable List<String> userIds) {
    public GitLabAiUsageDataCodeSuggestionEventsFilter {
        events = ListUtils.copy(events);
        userIds = ListUtils.copy(userIds);
    }
}
