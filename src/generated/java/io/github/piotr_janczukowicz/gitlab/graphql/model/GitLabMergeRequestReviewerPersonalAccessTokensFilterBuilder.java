package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder {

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

    private GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder() {}

    public static GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder builder() {
        return new GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder();
    }

    public static GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder builder(final GitLabMergeRequestReviewerPersonalAccessTokensFilter from) {
        return new GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder()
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

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder sort(final GitLabAccessTokenSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder state(final GitLabAccessTokenState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabMergeRequestReviewerPersonalAccessTokensFilter build() {
        return new GitLabMergeRequestReviewerPersonalAccessTokensFilter(id, search, sort, state, revoked, expiresBefore, expiresAfter, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter);
    }
}
