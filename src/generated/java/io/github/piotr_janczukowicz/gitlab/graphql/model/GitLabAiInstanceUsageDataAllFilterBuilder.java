package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabAiInstanceUsageDataAllFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private List<GitLabAiUsageEventType> events;
    private List<String> userIds;

    private GitLabAiInstanceUsageDataAllFilterBuilder() {}

    public static GitLabAiInstanceUsageDataAllFilterBuilder builder() {
        return new GitLabAiInstanceUsageDataAllFilterBuilder();
    }

    public static GitLabAiInstanceUsageDataAllFilterBuilder builder(final GitLabAiInstanceUsageDataAllFilter from) {
        return new GitLabAiInstanceUsageDataAllFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .events(from.events())
                .userIds(from.userIds());
    }

    public GitLabAiInstanceUsageDataAllFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabAiInstanceUsageDataAllFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabAiInstanceUsageDataAllFilterBuilder events(final List<GitLabAiUsageEventType> events) {
        this.events = events;
        return this;
    }

    public GitLabAiInstanceUsageDataAllFilterBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabAiInstanceUsageDataAllFilter build() {
        return new GitLabAiInstanceUsageDataAllFilter(startDate, endDate, events, userIds);
    }
}
