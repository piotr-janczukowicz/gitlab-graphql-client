package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabUserCorePersonalAccessTokensFilterBuilder {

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

    private GitLabUserCorePersonalAccessTokensFilterBuilder() {}

    public static GitLabUserCorePersonalAccessTokensFilterBuilder builder() {
        return new GitLabUserCorePersonalAccessTokensFilterBuilder();
    }

    public static GitLabUserCorePersonalAccessTokensFilterBuilder builder(final GitLabUserCorePersonalAccessTokensFilter from) {
        return new GitLabUserCorePersonalAccessTokensFilterBuilder()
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

    public GitLabUserCorePersonalAccessTokensFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder sort(final GitLabAccessTokenSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder state(final GitLabAccessTokenState state) {
        this.state = state;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder expiresBefore(final LocalDate expiresBefore) {
        this.expiresBefore = expiresBefore;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder expiresAfter(final LocalDate expiresAfter) {
        this.expiresAfter = expiresAfter;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitLabUserCorePersonalAccessTokensFilter build() {
        return new GitLabUserCorePersonalAccessTokensFilter(id, search, sort, state, revoked, expiresBefore, expiresAfter, createdBefore, createdAfter, lastUsedBefore, lastUsedAfter);
    }
}
