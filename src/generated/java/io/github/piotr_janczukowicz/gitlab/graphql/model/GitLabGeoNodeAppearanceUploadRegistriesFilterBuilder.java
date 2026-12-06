package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder builder(final GitLabGeoNodeAppearanceUploadRegistriesFilter from) {
        return new GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeAppearanceUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeAppearanceUploadRegistriesFilter build() {
        return new GitLabGeoNodeAppearanceUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
