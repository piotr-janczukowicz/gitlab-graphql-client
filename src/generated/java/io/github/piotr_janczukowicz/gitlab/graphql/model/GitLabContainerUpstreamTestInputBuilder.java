package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabContainerUpstreamTestInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String url;
    private String username;
    private String password;
    private String id;

    private GitLabContainerUpstreamTestInputBuilder() {}

    public static GitLabContainerUpstreamTestInputBuilder builder() {
        return new GitLabContainerUpstreamTestInputBuilder();
    }

    public static GitLabContainerUpstreamTestInputBuilder builder(final GitLabContainerUpstreamTestInput from) {
        return new GitLabContainerUpstreamTestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .url(from.url())
                .username(from.username())
                .password(from.password())
                .id(from.id());
    }

    public GitLabContainerUpstreamTestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabContainerUpstreamTestInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabContainerUpstreamTestInputBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabContainerUpstreamTestInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabContainerUpstreamTestInputBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitLabContainerUpstreamTestInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabContainerUpstreamTestInput build() {
        return new GitLabContainerUpstreamTestInput(clientMutationId, groupPath, url, username, password, id);
    }
}
