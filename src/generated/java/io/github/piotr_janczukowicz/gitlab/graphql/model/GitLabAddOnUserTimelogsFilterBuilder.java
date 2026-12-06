package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAddOnUserTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabAddOnUserTimelogsFilterBuilder() {}

    public static GitLabAddOnUserTimelogsFilterBuilder builder() {
        return new GitLabAddOnUserTimelogsFilterBuilder();
    }

    public static GitLabAddOnUserTimelogsFilterBuilder builder(final GitLabAddOnUserTimelogsFilter from) {
        return new GitLabAddOnUserTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabAddOnUserTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabAddOnUserTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAddOnUserTimelogsFilter build() {
        return new GitLabAddOnUserTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
