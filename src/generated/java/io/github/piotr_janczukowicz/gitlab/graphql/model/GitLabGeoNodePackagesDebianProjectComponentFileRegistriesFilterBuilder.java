package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder() {}

    public static GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder builder() {
        return new GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder();
    }

    public static GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder builder(final GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter from) {
        return new GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter build() {
        return new GitLabGeoNodePackagesDebianProjectComponentFileRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
