package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder builder(final GitLabGeoNodeImportExportUploadUploadRegistriesFilter from) {
        return new GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeImportExportUploadUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeImportExportUploadUploadRegistriesFilter build() {
        return new GitLabGeoNodeImportExportUploadUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
