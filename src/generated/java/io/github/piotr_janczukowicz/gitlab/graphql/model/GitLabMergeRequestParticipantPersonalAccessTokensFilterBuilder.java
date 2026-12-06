package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder {

    private String id;
    private String search;
    private GitLabAccessTokenSort sort;
    private GitLabAccessTokenState state;
    private Boolean revoked;
    private LocalDate expiresBefore;
    private LocalDate expiresAfter;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;

    private GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder() {}

    public static GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder builder() {
        return new GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder();
    }

    public static GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder builder(final GitLabMergeRequestParticipantPersonalAccessTokensFilter from) {
        return new GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder()
                .id(from.id())
                .search(from.search())
                .sort(from.sort())
                .state(from.state())
                .revoked(from.revoked())
                .expiresBefore(from.expiresBefore())
                .expiresAfter(from.expiresAfter())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .lastUsedBefore(from.lastUsedBefore())
                .lastUsedAfter(from.lastUsedAfter());
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder sort(final GitLabAccessTokenSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder state(final GitLabAccessTokenState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabMergeRequestParticipantPersonalAccessTokensFilter build() {
        return new GitLabMergeRequestParticipantPersonalAccessTokensFilter(id, search, sort, state, revoked, expiresBefore, expiresAfter, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter);
    }
}
