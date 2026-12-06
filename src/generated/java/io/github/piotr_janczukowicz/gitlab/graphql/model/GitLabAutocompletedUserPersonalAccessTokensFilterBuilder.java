package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabAutocompletedUserPersonalAccessTokensFilterBuilder {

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

    private GitLabAutocompletedUserPersonalAccessTokensFilterBuilder() {}

    public static GitLabAutocompletedUserPersonalAccessTokensFilterBuilder builder() {
        return new GitLabAutocompletedUserPersonalAccessTokensFilterBuilder();
    }

    public static GitLabAutocompletedUserPersonalAccessTokensFilterBuilder builder(final GitLabAutocompletedUserPersonalAccessTokensFilter from) {
        return new GitLabAutocompletedUserPersonalAccessTokensFilterBuilder()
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

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder sort(final GitLabAccessTokenSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder state(final GitLabAccessTokenState state) {
        this.state = state;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabAutocompletedUserPersonalAccessTokensFilter build() {
        return new GitLabAutocompletedUserPersonalAccessTokensFilter(id, search, sort, state, revoked, expiresBefore, expiresAfter, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter);
    }
}
