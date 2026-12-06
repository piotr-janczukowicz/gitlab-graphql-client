package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder builder(final GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter from) {
        return new GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter build() {
        return new GitLabGeoNodeBulkImportExportUploadUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
