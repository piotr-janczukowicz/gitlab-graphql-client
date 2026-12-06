package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUserCoreTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabUserCoreTimelogsFilterBuilder() {}

    public static GitLabUserCoreTimelogsFilterBuilder builder() {
        return new GitLabUserCoreTimelogsFilterBuilder();
    }

    public static GitLabUserCoreTimelogsFilterBuilder builder(final GitLabUserCoreTimelogsFilter from) {
        return new GitLabUserCoreTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabUserCoreTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserCoreTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserCoreTimelogsFilter build() {
        return new GitLabUserCoreTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
