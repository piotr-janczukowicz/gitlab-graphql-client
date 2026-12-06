package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder builder(final GitLabGeoNodeDependencyProxyManifestRegistriesFilter from) {
        return new GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDependencyProxyManifestRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDependencyProxyManifestRegistriesFilter build() {
        return new GitLabGeoNodeDependencyProxyManifestRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
