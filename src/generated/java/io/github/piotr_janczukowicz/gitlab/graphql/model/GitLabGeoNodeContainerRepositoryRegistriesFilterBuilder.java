package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder() {}

    public static GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder builder(final GitLabGeoNodeContainerRepositoryRegistriesFilter from) {
        return new GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeContainerRepositoryRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeContainerRepositoryRegistriesFilter build() {
        return new GitLabGeoNodeContainerRepositoryRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
