package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabAiUsageDataCodeSuggestionEventsFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private List<GitLabAiUsageEventType> events;
    private List<String> userIds;

    private GitLabAiUsageDataCodeSuggestionEventsFilterBuilder() {}

    public static GitLabAiUsageDataCodeSuggestionEventsFilterBuilder builder() {
        return new GitLabAiUsageDataCodeSuggestionEventsFilterBuilder();
    }

    public static GitLabAiUsageDataCodeSuggestionEventsFilterBuilder builder(final GitLabAiUsageDataCodeSuggestionEventsFilter from) {
        return new GitLabAiUsageDataCodeSuggestionEventsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .events(from.events())
                .userIds(from.userIds());
    }

    public GitLabAiUsageDataCodeSuggestionEventsFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabAiUsageDataCodeSuggestionEventsFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabAiUsageDataCodeSuggestionEventsFilterBuilder events(final List<GitLabAiUsageEventType> events) {
        this.events = events;
        return this;
    }

    public GitLabAiUsageDataCodeSuggestionEventsFilterBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabAiUsageDataCodeSuggestionEventsFilter build() {
        return new GitLabAiUsageDataCodeSuggestionEventsFilter(startDate, endDate, events, userIds);
    }
}
