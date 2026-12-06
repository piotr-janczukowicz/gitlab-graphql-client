package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder builder(final GitLabGeoNodeDesignManagementRepositoryRegistriesFilter from) {
        return new GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDesignManagementRepositoryRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDesignManagementRepositoryRegistriesFilter build() {
        return new GitLabGeoNodeDesignManagementRepositoryRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
