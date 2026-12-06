package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder() {}

    public static GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder builder() {
        return new GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder();
    }

    public static GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder builder(final GitLabGeoNodePackagesNugetSymbolRegistriesFilter from) {
        return new GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodePackagesNugetSymbolRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodePackagesNugetSymbolRegistriesFilter build() {
        return new GitLabGeoNodePackagesNugetSymbolRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
