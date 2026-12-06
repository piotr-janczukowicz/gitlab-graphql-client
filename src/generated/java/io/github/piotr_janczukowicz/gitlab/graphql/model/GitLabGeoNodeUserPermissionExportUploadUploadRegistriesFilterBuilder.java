package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder builder(final GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter from) {
        return new GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter build() {
        return new GitLabGeoNodeUserPermissionExportUploadUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
