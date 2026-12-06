package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMergeRequestParticipantTimelogsFilterBuilder {

    private Instant startDate;
    private Instant endDate;
    private Instant startTime;
    private Instant endTime;
    private String projectId;
    private String groupId;
    private String username;
    private GitLabTimelogSort sort;

    private GitLabMergeRequestParticipantTimelogsFilterBuilder() {}

    public static GitLabMergeRequestParticipantTimelogsFilterBuilder builder() {
        return new GitLabMergeRequestParticipantTimelogsFilterBuilder();
    }

    public static GitLabMergeRequestParticipantTimelogsFilterBuilder builder(final GitLabMergeRequestParticipantTimelogsFilter from) {
        return new GitLabMergeRequestParticipantTimelogsFilterBuilder()
                .startDate(from.startDate())
                .endDate(from.endDate())
                .startTime(from.startTime())
                .endTime(from.endTime())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .username(from.username())
                .sort(from.sort());
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder startTime(final Instant startTime) {
        this.startTime = startTime;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder endTime(final Instant endTime) {
        this.endTime = endTime;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilterBuilder sort(final GitLabTimelogSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestParticipantTimelogsFilter build() {
        return new GitLabMergeRequestParticipantTimelogsFilter(startDate, endDate, startTime, endTime, projectId, groupId, username, sort);
    }
}
