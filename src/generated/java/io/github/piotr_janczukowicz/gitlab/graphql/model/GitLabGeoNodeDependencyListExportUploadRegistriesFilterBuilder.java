package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder builder(final GitLabGeoNodeDependencyListExportUploadRegistriesFilter from) {
        return new GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDependencyListExportUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDependencyListExportUploadRegistriesFilter build() {
        return new GitLabGeoNodeDependencyListExportUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
