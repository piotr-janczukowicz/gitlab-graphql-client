package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestAssigneeTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabMergeRequestAssigneeTimelogsFilterBuilder() {}

    public static GitLabMergeRequestAssigneeTimelogsFilterBuilder builder() {
        return new GitLabMergeRequestAssigneeTimelogsFilterBuilder();
    }

    public static GitLabMergeRequestAssigneeTimelogsFilterBuilder builder(final GitLabMergeRequestAssigneeTimelogsFilter from) {
        return new GitLabMergeRequestAssigneeTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAssigneeTimelogsFilter build() {
        return new GitLabMergeRequestAssigneeTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
