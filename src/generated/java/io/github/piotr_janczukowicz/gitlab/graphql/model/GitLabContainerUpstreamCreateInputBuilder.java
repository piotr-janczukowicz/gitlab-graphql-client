package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerUpstreamCreateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private String url;
    private Integer cacheValidityHours;
    private String username;
    private String password;

    private GitLabContainerUpstreamCreateInputBuilder() {}

    public static GitLabContainerUpstreamCreateInputBuilder builder() {
        return new GitLabContainerUpstreamCreateInputBuilder();
    }

    public static GitLabContainerUpstreamCreateInputBuilder builder(final GitLabContainerUpstreamCreateInput from) {
        return new GitLabContainerUpstreamCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .url(from.url())
                .cacheValidityHours(from.cacheValidityHours())
                .username(from.username())
                .password(from.password());
    }

    public GitLabContainerUpstreamCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder cacheValidityHours(final Integer cacheValidityHours) {
        this.cacheValidityHours = cacheValidityHours;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabContainerUpstreamCreateInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabContainerUpstreamCreateInput build() {
        return new GitLabContainerUpstreamCreateInput(clientMutationId, id, name, description, url, cacheValidityHours, username, password);
    }
}
