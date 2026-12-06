package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder() {}

    public static GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder builder(final GitLabGeoNodeProjectRepositoryRegistriesFilter from) {
        return new GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeProjectRepositoryRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeProjectRepositoryRegistriesFilter build() {
        return new GitLabGeoNodeProjectRepositoryRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
