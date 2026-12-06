package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodeJobArtifactRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodeJobArtifactRegistriesFilterBuilder() {}

    public static GitLabGeoNodeJobArtifactRegistriesFilterBuilder builder() {
        return new GitLabGeoNodeJobArtifactRegistriesFilterBuilder();
    }

    public static GitLabGeoNodeJobArtifactRegistriesFilterBuilder builder(final GitLabGeoNodeJobArtifactRegistriesFilter from) {
        return new GitLabGeoNodeJobArtifactRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodeJobArtifactRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodeJobArtifactRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodeJobArtifactRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodeJobArtifactRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodeJobArtifactRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodeJobArtifactRegistriesFilter build() {
        return new GitLabGeoNodeJobArtifactRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
