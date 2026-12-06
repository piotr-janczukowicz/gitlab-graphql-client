package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCurrentUserTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabCurrentUserTimelogsFilterBuilder() {}

    public static GitLabCurrentUserTimelogsFilterBuilder builder() {
        return new GitLabCurrentUserTimelogsFilterBuilder();
    }

    public static GitLabCurrentUserTimelogsFilterBuilder builder(final GitLabCurrentUserTimelogsFilter from) {
        return new GitLabCurrentUserTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabCurrentUserTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabCurrentUserTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserTimelogsFilter build() {
        return new GitLabCurrentUserTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
