package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder builder(final GitLabGeoNodeDependencyProxyBlobRegistriesFilter from) {
        return new GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDependencyProxyBlobRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDependencyProxyBlobRegistriesFilter build() {
        return new GitLabGeoNodeDependencyProxyBlobRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
