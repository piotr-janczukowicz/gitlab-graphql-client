package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder builder(final GitLabGeoNodeDesignManagementActionUploadRegistriesFilter from) {
        return new GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeDesignManagementActionUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeDesignManagementActionUploadRegistriesFilter build() {
        return new GitLabGeoNodeDesignManagementActionUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
