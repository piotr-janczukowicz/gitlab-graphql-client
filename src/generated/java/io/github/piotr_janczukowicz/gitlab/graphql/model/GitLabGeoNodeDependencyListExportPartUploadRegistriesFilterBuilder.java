package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder builder(final GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter from) {
        return new GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDependencyListExportPartUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter build() {
        return new GitLabGeoNodeDependencyListExportPartUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
