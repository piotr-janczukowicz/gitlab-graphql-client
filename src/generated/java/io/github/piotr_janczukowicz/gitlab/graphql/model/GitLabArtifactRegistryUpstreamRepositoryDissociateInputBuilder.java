package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabArtifactRegistryRepositoryFormat format;
    private String associationId;

    private GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder() {}

    public static GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder builder() {
        return new GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder();
    }

    public static GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder builder(final GitLabArtifactRegistryUpstreamRepositoryDissociateInput from) {
        return new GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .format(from.format())
                .associationId(from.associationId());
    }

    public GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder format(final GitLabArtifactRegistryRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder associationId(final String associationId) {
        this.associationId = associationId;
        return this;
    }

    public GitLabArtifactRegistryUpstreamRepositoryDissociateInput build() {
        return new GitLabArtifactRegistryUpstreamRepositoryDissociateInput(clientMutationId, name, format, associationId);
    }
}
