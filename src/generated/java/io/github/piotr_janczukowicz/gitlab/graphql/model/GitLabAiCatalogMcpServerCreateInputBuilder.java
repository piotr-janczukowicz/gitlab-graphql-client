package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiCatalogMcpServerCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String description;
    private String url;
    private String homepageUrl;
    private GitLabAiCatalogMcpServerTransport transport;
    private GitLabAiCatalogMcpServerAuthType authType;
    private String oauthClientId;
    private String oauthClientSecret;

    private GitLabAiCatalogMcpServerCreateInputBuilder() {}

    public static GitLabAiCatalogMcpServerCreateInputBuilder builder() {
        return new GitLabAiCatalogMcpServerCreateInputBuilder();
    }

    public static GitLabAiCatalogMcpServerCreateInputBuilder builder(final GitLabAiCatalogMcpServerCreateInput from) {
        return new GitLabAiCatalogMcpServerCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .description(from.description())
                .url(from.url())
                .homepageUrl(from.homepageUrl())
                .transport(from.transport())
                .authType(from.authType())
                .oauthClientId(from.oauthClientId())
                .oauthClientSecret(from.oauthClientSecret());
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder homepageUrl(final String homepageUrl) {
        this.homepageUrl = homepageUrl;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder transport(final GitLabAiCatalogMcpServerTransport transport) {
        this.transport = transport;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder authType(final GitLabAiCatalogMcpServerAuthType authType) {
        this.authType = authType;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder oauthClientId(final String oauthClientId) {
        this.oauthClientId = oauthClientId;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInputBuilder oauthClientSecret(final String oauthClientSecret) {
        this.oauthClientSecret = oauthClientSecret;
        return this;
    }

    public GitLabAiCatalogMcpServerCreateInput build() {
        return new GitLabAiCatalogMcpServerCreateInput(clientMutationId, name, description, url, homepageUrl, transport, authType, oauthClientId, oauthClientSecret);
    }
}
