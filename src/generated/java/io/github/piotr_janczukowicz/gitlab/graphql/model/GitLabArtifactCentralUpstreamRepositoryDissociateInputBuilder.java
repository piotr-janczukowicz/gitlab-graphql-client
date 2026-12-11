package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder {

    private String clientMutationId;
    private String name;
    private GitLabArtifactCentralRepositoryFormat format;
    private String associationId;

    private GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder() {}

    public static GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder builder() {
        return new GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder();
    }

    public static GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder builder(final GitLabArtifactCentralUpstreamRepositoryDissociateInput from) {
        return new GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .format(from.format())
                .associationId(from.associationId());
    }

    public GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder format(final GitLabArtifactCentralRepositoryFormat format) {
        this.format = format;
        return this;
    }

    public GitLabArtifactCentralUpstreamRepositoryDissociateInputBuilder associationId(final String associationId) {
        this.associationId = associationId;
        return this;
    }

    public GitLabArtifactCentralUpstreamRepositoryDissociateInput build() {
        return new GitLabArtifactCentralUpstreamRepositoryDissociateInput(clientMutationId, name, format, associationId);
    }
}
