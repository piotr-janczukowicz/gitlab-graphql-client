package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAutocompletedUserTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabAutocompletedUserTimelogsFilterBuilder() {}

    public static GitLabAutocompletedUserTimelogsFilterBuilder builder() {
        return new GitLabAutocompletedUserTimelogsFilterBuilder();
    }

    public static GitLabAutocompletedUserTimelogsFilterBuilder builder(final GitLabAutocompletedUserTimelogsFilter from) {
        return new GitLabAutocompletedUserTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserTimelogsFilter build() {
        return new GitLabAutocompletedUserTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
