package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodePackageFileRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodePackageFileRegistriesFilterBuilder() {}

    public static GitLabGeoNodePackageFileRegistriesFilterBuilder builder() {
        return new GitLabGeoNodePackageFileRegistriesFilterBuilder();
    }

    public static GitLabGeoNodePackageFileRegistriesFilterBuilder builder(final GitLabGeoNodePackageFileRegistriesFilter from) {
        return new GitLabGeoNodePackageFileRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodePackageFileRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodePackageFileRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodePackageFileRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodePackageFileRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodePackageFileRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodePackageFileRegistriesFilter build() {
        return new GitLabGeoNodePackageFileRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
