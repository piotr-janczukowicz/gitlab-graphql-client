package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder() {}

    public static GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder builder(final GitLabGeoNodeGroupWikiRepositoryRegistriesFilter from) {
        return new GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeGroupWikiRepositoryRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeGroupWikiRepositoryRegistriesFilter build() {
        return new GitLabGeoNodeGroupWikiRepositoryRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
