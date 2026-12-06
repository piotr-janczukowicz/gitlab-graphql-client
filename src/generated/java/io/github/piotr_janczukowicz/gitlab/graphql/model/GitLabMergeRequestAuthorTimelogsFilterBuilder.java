package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestAuthorTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabMergeRequestAuthorTimelogsFilterBuilder() {}

    public static GitLabMergeRequestAuthorTimelogsFilterBuilder builder() {
        return new GitLabMergeRequestAuthorTimelogsFilterBuilder();
    }

    public static GitLabMergeRequestAuthorTimelogsFilterBuilder builder(final GitLabMergeRequestAuthorTimelogsFilter from) {
        return new GitLabMergeRequestAuthorTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAuthorTimelogsFilter build() {
        return new GitLabMergeRequestAuthorTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
