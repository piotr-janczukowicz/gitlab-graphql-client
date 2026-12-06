package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabAiUsageDataAllFilterBuilder {

    private LocalDate startDate;
    private LocalDate endDate;
    private List<GitLabAiUsageEventType> events;
    private List<String> userIds;

    private GitLabAiUsageDataAllFilterBuilder() {}

    public static GitLabAiUsageDataAllFilterBuilder builder() {
        return new GitLabAiUsageDataAllFilterBuilder();
    }

    public static GitLabAiUsageDataAllFilterBuilder builder(final GitLabAiUsageDataAllFilter from) {
        return new GitLabAiUsageDataAllFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .events(from.events())
                .userIds(from.userIds());
    }

    public GitLabAiUsageDataAllFilterBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabAiUsageDataAllFilterBuilder endDate(final LocalDate endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabAiUsageDataAllFilterBuilder events(final List<GitLabAiUsageEventType> events) {
        this.events = events;
        return this;
    }

    public GitLabAiUsageDataAllFilterBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabAiUsageDataAllFilter build() {
        return new GitLabAiUsageDataAllFilter(startDate, endDate, events, userIds);
    }
}
