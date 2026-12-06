package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdApplicationLinkCreateInputBuilder {

    private String clientMutationId;
    private String applicationId;
    private String name;
    private String url;
    private GitLabCdApplicationLinkType linkType;

    private GitLabCdApplicationLinkCreateInputBuilder() {}

    public static GitLabCdApplicationLinkCreateInputBuilder builder() {
        return new GitLabCdApplicationLinkCreateInputBuilder();
    }

    public static GitLabCdApplicationLinkCreateInputBuilder builder(final GitLabCdApplicationLinkCreateInput from) {
        return new GitLabCdApplicationLinkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .applicationId(from.applicationId())
                .name(from.name())
                .url(from.url())
                .linkType(from.linkType());
    }

    public GitLabCdApplicationLinkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdApplicationLinkCreateInputBuilder applicationId(final String applicationId) {
        this.applicationId = applicationId;
        return this;
    }

    public GitLabCdApplicationLinkCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCdApplicationLinkCreateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabCdApplicationLinkCreateInputBuilder linkType(final GitLabCdApplicationLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabCdApplicationLinkCreateInput build() {
        return new GitLabCdApplicationLinkCreateInput(clientMutationId, applicationId, name, url, linkType);
    }
}
