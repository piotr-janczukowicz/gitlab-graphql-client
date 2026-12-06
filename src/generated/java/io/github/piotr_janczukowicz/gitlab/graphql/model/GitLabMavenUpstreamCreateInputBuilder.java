package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenUpstreamCreateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private String url;
    private Integer cacheValidityHours;
    private Integer metadataCacheValidityHours;
    private String username;
    private String password;

    private GitLabMavenUpstreamCreateInputBuilder() {}

    public static GitLabMavenUpstreamCreateInputBuilder builder() {
        return new GitLabMavenUpstreamCreateInputBuilder();
    }

    public static GitLabMavenUpstreamCreateInputBuilder builder(final GitLabMavenUpstreamCreateInput from) {
        return new GitLabMavenUpstreamCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .url(from.url())
                .cacheValidityHours(from.cacheValidityHours())
                .metadataCacheValidityHours(from.metadataCacheValidityHours())
                .username(from.username())
                .password(from.password());
    }

    public GitLabMavenUpstreamCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder cacheValidityHours(final Integer cacheValidityHours) {
        this.cacheValidityHours = cacheValidityHours;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder metadataCacheValidityHours(final Integer metadataCacheValidityHours) {
        this.metadataCacheValidityHours = metadataCacheValidityHours;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMavenUpstreamCreateInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabMavenUpstreamCreateInput build() {
        return new GitLabMavenUpstreamCreateInput(clientMutationId, id, name, description, url, cacheValidityHours, metadataCacheValidityHours, username, password);
    }
}
