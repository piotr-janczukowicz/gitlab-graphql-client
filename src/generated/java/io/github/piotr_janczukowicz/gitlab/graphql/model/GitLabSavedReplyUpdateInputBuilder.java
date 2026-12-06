package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSavedReplyUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String content;
    private String id;

    private GitLabSavedReplyUpdateInputBuilder() {}

    public static GitLabSavedReplyUpdateInputBuilder builder() {
        return new GitLabSavedReplyUpdateInputBuilder();
    }

    public static GitLabSavedReplyUpdateInputBuilder builder(final GitLabSavedReplyUpdateInput from) {
        return new GitLabSavedReplyUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .content(from.content())
                .id(from.id());
    }

    public GitLabSavedReplyUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSavedReplyUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSavedReplyUpdateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabSavedReplyUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabSavedReplyUpdateInput build() {
        return new GitLabSavedReplyUpdateInput(clientMutationId, name, content, id);
    }
}
