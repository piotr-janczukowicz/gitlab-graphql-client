package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabGroupTimelogsFilterBuilder() {}

    public static GitLabGroupTimelogsFilterBuilder builder() {
        return new GitLabGroupTimelogsFilterBuilder();
    }

    public static GitLabGroupTimelogsFilterBuilder builder(final GitLabGroupTimelogsFilter from) {
        return new GitLabGroupTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabGroupTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupTimelogsFilter build() {
        return new GitLabGroupTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
