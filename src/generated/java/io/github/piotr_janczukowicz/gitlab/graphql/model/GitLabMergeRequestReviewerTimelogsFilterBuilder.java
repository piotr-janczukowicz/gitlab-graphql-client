package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestReviewerTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabMergeRequestReviewerTimelogsFilterBuilder() {}

    public static GitLabMergeRequestReviewerTimelogsFilterBuilder builder() {
        return new GitLabMergeRequestReviewerTimelogsFilterBuilder();
    }

    public static GitLabMergeRequestReviewerTimelogsFilterBuilder builder(final GitLabMergeRequestReviewerTimelogsFilter from) {
        return new GitLabMergeRequestReviewerTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestReviewerTimelogsFilter build() {
        return new GitLabMergeRequestReviewerTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
