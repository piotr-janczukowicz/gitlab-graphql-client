package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder builder(final GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter from) {
        return new GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter build() {
        return new GitLabGeoNodeProjectImportExportRelationExportUploadUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
