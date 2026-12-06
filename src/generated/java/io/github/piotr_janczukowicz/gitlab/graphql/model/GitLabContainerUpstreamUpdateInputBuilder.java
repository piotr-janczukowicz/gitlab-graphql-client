package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerUpstreamUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private String description;
    private String url;
    private Integer cacheValidityHours;
    private String username;
    private String password;

    private GitLabContainerUpstreamUpdateInputBuilder() {}

    public static GitLabContainerUpstreamUpdateInputBuilder builder() {
        return new GitLabContainerUpstreamUpdateInputBuilder();
    }

    public static GitLabContainerUpstreamUpdateInputBuilder builder(final GitLabContainerUpstreamUpdateInput from) {
        return new GitLabContainerUpstreamUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .url(from.url())
                .cacheValidityHours(from.cacheValidityHours())
                .username(from.username())
                .password(from.password());
    }

    public GitLabContainerUpstreamUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder cacheValidityHours(final Integer cacheValidityHours) {
        this.cacheValidityHours = cacheValidityHours;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabContainerUpstreamUpdateInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabContainerUpstreamUpdateInput build() {
        return new GitLabContainerUpstreamUpdateInput(clientMutationId, id, name, description, url, cacheValidityHours, username, password);
    }
}
