package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder() {}

    public static GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder builder(final GitLabGeoNodeSnippetRepositoryRegistriesFilter from) {
        return new GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeSnippetRepositoryRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeSnippetRepositoryRegistriesFilter build() {
        return new GitLabGeoNodeSnippetRepositoryRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
