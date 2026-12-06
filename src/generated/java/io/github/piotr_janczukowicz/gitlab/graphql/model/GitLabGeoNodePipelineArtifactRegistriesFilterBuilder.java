package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoNodePipelineArtifactRegistriesFilterBuilder {

    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;
    private String keyword;
    private GitLabGeoRegistrySort sort;

    private GitLabGeoNodePipelineArtifactRegistriesFilterBuilder() {}

    public static GitLabGeoNodePipelineArtifactRegistriesFilterBuilder builder() {
        return new GitLabGeoNodePipelineArtifactRegistriesFilterBuilder();
    }

    public static GitLabGeoNodePipelineArtifactRegistriesFilterBuilder builder(final GitLabGeoNodePipelineArtifactRegistriesFilter from) {
        return new GitLabGeoNodePipelineArtifactRegistriesFilterBuilder()
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState())
                .keyword(from.keyword())
                .sort(from.sort());
    }

    public GitLabGeoNodePipelineArtifactRegistriesFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoNodePipelineArtifactRegistriesFilterBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoNodePipelineArtifactRegistriesFilterBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoNodePipelineArtifactRegistriesFilterBuilder keyword(final String keyword) {
        this.keyword = keyword;
        return this;
    }

    public GitLabGeoNodePipelineArtifactRegistriesFilterBuilder sort(final GitLabGeoRegistrySort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGeoNodePipelineArtifactRegistriesFilter build() {
        return new GitLabGeoNodePipelineArtifactRegistriesFilter(ids, replicationState, verificationState, keyword, sort);
    }
}
