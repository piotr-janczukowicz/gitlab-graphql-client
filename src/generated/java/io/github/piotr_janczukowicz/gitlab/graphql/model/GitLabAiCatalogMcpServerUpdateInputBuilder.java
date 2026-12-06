package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogMcpServerUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private String url;
    private String homepageUrl;
    private GitLabAiCatalogMcpServerTransport transport;
    private GitLabAiCatalogMcpServerAuthType authType;
    private String oauthClientId;
    private String oauthClientSecret;

    private GitLabAiCatalogMcpServerUpdateInputBuilder() {}

    public static GitLabAiCatalogMcpServerUpdateInputBuilder builder() {
        return new GitLabAiCatalogMcpServerUpdateInputBuilder();
    }

    public static GitLabAiCatalogMcpServerUpdateInputBuilder builder(final GitLabAiCatalogMcpServerUpdateInput from) {
        return new GitLabAiCatalogMcpServerUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .url(from.url())
                .homepageUrl(from.homepageUrl())
                .transport(from.transport())
                .authType(from.authType())
                .oauthClientId(from.oauthClientId())
                .oauthClientSecret(from.oauthClientSecret());
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder homepageUrl(final String homepageUrl) {
        this.homepageUrl = homepageUrl;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder transport(final GitLabAiCatalogMcpServerTransport transport) {
        this.transport = transport;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder authType(final GitLabAiCatalogMcpServerAuthType authType) {
        this.authType = authType;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder oauthClientId(final String oauthClientId) {
        this.oauthClientId = oauthClientId;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInputBuilder oauthClientSecret(final String oauthClientSecret) {
        this.oauthClientSecret = oauthClientSecret;
        return this;
    }

    public GitLabAiCatalogMcpServerUpdateInput build() {
        return new GitLabAiCatalogMcpServerUpdateInput(clientMutationId, id, name, description, url, homepageUrl, transport, authType, oauthClientId, oauthClientSecret);
    }
}
