package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder builder(final GitLabGeoNodeOrganizationDetailUploadRegistriesFilter from) {
        return new GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeOrganizationDetailUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeOrganizationDetailUploadRegistriesFilter build() {
        return new GitLabGeoNodeOrganizationDetailUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
