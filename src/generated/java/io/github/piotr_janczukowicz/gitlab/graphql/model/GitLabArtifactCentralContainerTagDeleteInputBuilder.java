package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactCentralContainerTagDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String imageId;
    private String tagName;

    private GitLabArtifactCentralContainerTagDeleteInputBuilder() {}

    public static GitLabArtifactCentralContainerTagDeleteInputBuilder builder() {
        return new GitLabArtifactCentralContainerTagDeleteInputBuilder();
    }

    public static GitLabArtifactCentralContainerTagDeleteInputBuilder builder(final GitLabArtifactCentralContainerTagDeleteInput from) {
        return new GitLabArtifactCentralContainerTagDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .imageId(from.imageId())
                .tagName(from.tagName());
    }

    public GitLabArtifactCentralContainerTagDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactCentralContainerTagDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactCentralContainerTagDeleteInputBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitLabArtifactCentralContainerTagDeleteInputBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabArtifactCentralContainerTagDeleteInput build() {
        return new GitLabArtifactCentralContainerTagDeleteInput(clientMutationId, name, imageId, tagName);
    }
}
