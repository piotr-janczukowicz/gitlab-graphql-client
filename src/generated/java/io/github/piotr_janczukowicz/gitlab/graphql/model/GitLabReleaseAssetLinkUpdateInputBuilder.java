package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseAssetLinkUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String url;
    private String directAssetPath;
    private GitLabReleaseAssetLinkType linkType;

    private GitLabReleaseAssetLinkUpdateInputBuilder() {}

    public static GitLabReleaseAssetLinkUpdateInputBuilder builder() {
        return new GitLabReleaseAssetLinkUpdateInputBuilder();
    }

    public static GitLabReleaseAssetLinkUpdateInputBuilder builder(final GitLabReleaseAssetLinkUpdateInput from) {
        return new GitLabReleaseAssetLinkUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .url(from.url())
                .directAssetPath(from.directAssetPath())
                .linkType(from.linkType());
    }

    public GitLabReleaseAssetLinkUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabReleaseAssetLinkUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabReleaseAssetLinkUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseAssetLinkUpdateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabReleaseAssetLinkUpdateInputBuilder directAssetPath(final String directAssetPath) {
        this.directAssetPath = directAssetPath;
        return this;
    }

    public GitLabReleaseAssetLinkUpdateInputBuilder linkType(final GitLabReleaseAssetLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabReleaseAssetLinkUpdateInput build() {
        return new GitLabReleaseAssetLinkUpdateInput(clientMutationId, id, name, url, directAssetPath, linkType);
    }
}
