package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabArtifactRegistryContainerTagDeleteInputBuilder {

    private String clientMutationId;
    private String name;
    private String imageId;
    private String tagName;

    private GitLabArtifactRegistryContainerTagDeleteInputBuilder() {}

    public static GitLabArtifactRegistryContainerTagDeleteInputBuilder builder() {
        return new GitLabArtifactRegistryContainerTagDeleteInputBuilder();
    }

    public static GitLabArtifactRegistryContainerTagDeleteInputBuilder builder(final GitLabArtifactRegistryContainerTagDeleteInput from) {
        return new GitLabArtifactRegistryContainerTagDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .imageId(from.imageId())
                .tagName(from.tagName());
    }

    public GitLabArtifactRegistryContainerTagDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabArtifactRegistryContainerTagDeleteInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabArtifactRegistryContainerTagDeleteInputBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitLabArtifactRegistryContainerTagDeleteInputBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabArtifactRegistryContainerTagDeleteInput build() {
        return new GitLabArtifactRegistryContainerTagDeleteInput(clientMutationId, name, imageId, tagName);
    }
}
