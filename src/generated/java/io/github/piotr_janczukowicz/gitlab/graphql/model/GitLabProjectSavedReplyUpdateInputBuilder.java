package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSavedReplyUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String content;
    private String id;

    private GitLabProjectSavedReplyUpdateInputBuilder() {}

    public static GitLabProjectSavedReplyUpdateInputBuilder builder() {
        return new GitLabProjectSavedReplyUpdateInputBuilder();
    }

    public static GitLabProjectSavedReplyUpdateInputBuilder builder(final GitLabProjectSavedReplyUpdateInput from) {
        return new GitLabProjectSavedReplyUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .content(from.content())
                .id(from.id());
    }

    public GitLabProjectSavedReplyUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSavedReplyUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectSavedReplyUpdateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectSavedReplyUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectSavedReplyUpdateInput build() {
        return new GitLabProjectSavedReplyUpdateInput(clientMutationId, name, content, id);
    }
}
