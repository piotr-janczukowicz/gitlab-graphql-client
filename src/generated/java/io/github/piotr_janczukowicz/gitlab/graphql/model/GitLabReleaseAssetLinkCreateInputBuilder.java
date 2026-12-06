package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseAssetLinkCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String url;
    private String directAssetPath;
    private GitLabReleaseAssetLinkType linkType;
    private String projectPath;
    private String tagName;

    private GitLabReleaseAssetLinkCreateInputBuilder() {}

    public static GitLabReleaseAssetLinkCreateInputBuilder builder() {
        return new GitLabReleaseAssetLinkCreateInputBuilder();
    }

    public static GitLabReleaseAssetLinkCreateInputBuilder builder(final GitLabReleaseAssetLinkCreateInput from) {
        return new GitLabReleaseAssetLinkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .url(from.url())
                .directAssetPath(from.directAssetPath())
                .linkType(from.linkType())
                .projectPath(from.projectPath())
                .tagName(from.tagName());
    }

    public GitLabReleaseAssetLinkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInputBuilder directAssetPath(final String directAssetPath) {
        this.directAssetPath = directAssetPath;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInputBuilder linkType(final GitLabReleaseAssetLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInputBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabReleaseAssetLinkCreateInput build() {
        return new GitLabReleaseAssetLinkCreateInput(clientMutationId, name, url, directAssetPath, linkType, projectPath, tagName);
    }
}
