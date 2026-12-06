package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabIssuableResourceLinkCreateInputBuilder {

    private String clientMutationId;
    private String id;
    private String link;
    private String linkText;
    private GitLabIssuableResourceLinkType linkType;

    private GitLabIssuableResourceLinkCreateInputBuilder() {}

    public static GitLabIssuableResourceLinkCreateInputBuilder builder() {
        return new GitLabIssuableResourceLinkCreateInputBuilder();
    }

    public static GitLabIssuableResourceLinkCreateInputBuilder builder(final GitLabIssuableResourceLinkCreateInput from) {
        return new GitLabIssuableResourceLinkCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .link(from.link())
                .linkText(from.linkText())
                .linkType(from.linkType());
    }

    public GitLabIssuableResourceLinkCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIssuableResourceLinkCreateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabIssuableResourceLinkCreateInputBuilder link(final String link) {
        this.link = link;
        return this;
    }

    public GitLabIssuableResourceLinkCreateInputBuilder linkText(final String linkText) {
        this.linkText = linkText;
        return this;
    }

    public GitLabIssuableResourceLinkCreateInputBuilder linkType(final GitLabIssuableResourceLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabIssuableResourceLinkCreateInput build() {
        return new GitLabIssuableResourceLinkCreateInput(clientMutationId, id, link, linkText, linkType);
    }
}
