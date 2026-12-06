package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseAssetLinkInputBuilder {

    private String name;
    private String url;
    private String directAssetPath;
    private GitLabReleaseAssetLinkType linkType;

    private GitLabReleaseAssetLinkInputBuilder() {}

    public static GitLabReleaseAssetLinkInputBuilder builder() {
        return new GitLabReleaseAssetLinkInputBuilder();
    }

    public static GitLabReleaseAssetLinkInputBuilder builder(final GitLabReleaseAssetLinkInput from) {
        return new GitLabReleaseAssetLinkInputBuilder()
                .name(from.name())
                .url(from.url())
                .directAssetPath(from.directAssetPath())
                .linkType(from.linkType());
    }

    public GitLabReleaseAssetLinkInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseAssetLinkInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabReleaseAssetLinkInputBuilder directAssetPath(final String directAssetPath) {
        this.directAssetPath = directAssetPath;
        return this;
    }

    public GitLabReleaseAssetLinkInputBuilder linkType(final GitLabReleaseAssetLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabReleaseAssetLinkInput build() {
        return new GitLabReleaseAssetLinkInput(name, url, directAssetPath, linkType);
    }
}
