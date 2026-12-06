package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder() {}

    public static GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder builder(final GitLabGeoNodeProjectWikiRepositoryRegistriesFilter from) {
        return new GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeProjectWikiRepositoryRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeProjectWikiRepositoryRegistriesFilter build() {
        return new GitLabGeoNodeProjectWikiRepositoryRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
