package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabReleaseAssetLinkDeleteInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabReleaseAssetLinkDeleteInputBuilder() {}

    public static GitLabReleaseAssetLinkDeleteInputBuilder builder() {
        return new GitLabReleaseAssetLinkDeleteInputBuilder();
    }

    public static GitLabReleaseAssetLinkDeleteInputBuilder builder(final GitLabReleaseAssetLinkDeleteInput from) {
        return new GitLabReleaseAssetLinkDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabReleaseAssetLinkDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabReleaseAssetLinkDeleteInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabReleaseAssetLinkDeleteInput build() {
        return new GitLabReleaseAssetLinkDeleteInput(clientMutationId, id);
    }
}
