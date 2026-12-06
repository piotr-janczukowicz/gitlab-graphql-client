package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdApplicationLinkUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String url;
    private GitLabCdApplicationLinkType linkType;

    private GitLabCdApplicationLinkUpdateInputBuilder() {}

    public static GitLabCdApplicationLinkUpdateInputBuilder builder() {
        return new GitLabCdApplicationLinkUpdateInputBuilder();
    }

    public static GitLabCdApplicationLinkUpdateInputBuilder builder(final GitLabCdApplicationLinkUpdateInput from) {
        return new GitLabCdApplicationLinkUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .url(from.url())
                .linkType(from.linkType());
    }

    public GitLabCdApplicationLinkUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdApplicationLinkUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabCdApplicationLinkUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdApplicationLinkUpdateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabCdApplicationLinkUpdateInputBuilder linkType(final GitLabCdApplicationLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabCdApplicationLinkUpdateInput build() {
        return new GitLabCdApplicationLinkUpdateInput(clientMutationId, id, name, url, linkType);
    }
}
