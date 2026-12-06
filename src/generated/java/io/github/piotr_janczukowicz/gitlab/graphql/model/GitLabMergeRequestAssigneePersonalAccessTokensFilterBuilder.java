package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder {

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

    private GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder() {}

    public static GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder builder() {
        return new GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder();
    }

    public static GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder builder(final GitLabMergeRequestAssigneePersonalAccessTokensFilter from) {
        return new GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder()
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

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder sort(final GitLabAccessTokenSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder state(final GitLabAccessTokenState state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabMergeRequestAssigneePersonalAccessTokensFilter build() {
        return new GitLabMergeRequestAssigneePersonalAccessTokensFilter(id, search, sort, state, revoked, expiresBefore, expiresAfter, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter);
    }
}
