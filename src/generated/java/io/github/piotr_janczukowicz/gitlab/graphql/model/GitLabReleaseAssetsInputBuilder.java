package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabReleaseAssetsInputBuilder {

    private List<GitLabReleaseAssetLinkInput> links;

    private GitLabReleaseAssetsInputBuilder() {}

    public static GitLabReleaseAssetsInputBuilder builder() {
        return new GitLabReleaseAssetsInputBuilder();
    }

    public static GitLabReleaseAssetsInputBuilder builder(final GitLabReleaseAssetsInput from) {
        return new GitLabReleaseAssetsInputBuilder()
                .links(from.links());
    }

    public GitLabReleaseAssetsInputBuilder links(final List<GitLabReleaseAssetLinkInput> links) {
        this.links = links;
        return this;
    }

    public GitLabReleaseAssetsInput build() {
        return new GitLabReleaseAssetsInput(links);
    }
}
