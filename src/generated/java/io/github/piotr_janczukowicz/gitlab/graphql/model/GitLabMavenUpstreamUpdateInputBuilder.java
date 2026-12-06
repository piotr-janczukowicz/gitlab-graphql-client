package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMavenUpstreamUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private String url;
    private Integer cacheValidityHours;
    private Integer metadataCacheValidityHours;
    private String username;
    private String password;

    private GitLabMavenUpstreamUpdateInputBuilder() {}

    public static GitLabMavenUpstreamUpdateInputBuilder builder() {
        return new GitLabMavenUpstreamUpdateInputBuilder();
    }

    public static GitLabMavenUpstreamUpdateInputBuilder builder(final GitLabMavenUpstreamUpdateInput from) {
        return new GitLabMavenUpstreamUpdateInputBuilder()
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

    public GitLabMavenUpstreamUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder cacheValidityHours(final Integer cacheValidityHours) {
        this.cacheValidityHours = cacheValidityHours;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder metadataCacheValidityHours(final Integer metadataCacheValidityHours) {
        this.metadataCacheValidityHours = metadataCacheValidityHours;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabMavenUpstreamUpdateInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabMavenUpstreamUpdateInput build() {
        return new GitLabMavenUpstreamUpdateInput(clientMutationId, id, name, description, url, cacheValidityHours, metadataCacheValidityHours, username, password);
    }
}
