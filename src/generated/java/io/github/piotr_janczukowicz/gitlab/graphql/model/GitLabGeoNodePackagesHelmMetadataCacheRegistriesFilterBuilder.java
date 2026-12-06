package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder() {}

    public static GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder builder() {
        return new GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder();
    }

    public static GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder builder(final GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter from) {
        return new GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter build() {
        return new GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
