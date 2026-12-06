package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeProjectUploadRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeProjectUploadRegistriesFilterBuilder() {}

    public static GitLabGeoNodeProjectUploadRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeProjectUploadRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeProjectUploadRegistriesFilterBuilder builder(final GitLabGeoNodeProjectUploadRegistriesFilter from) {
        return new GitLabGeoNodeProjectUploadRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeProjectUploadRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeProjectUploadRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeProjectUploadRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeProjectUploadRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeProjectUploadRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeProjectUploadRegistriesFilter build() {
        return new GitLabGeoNodeProjectUploadRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
