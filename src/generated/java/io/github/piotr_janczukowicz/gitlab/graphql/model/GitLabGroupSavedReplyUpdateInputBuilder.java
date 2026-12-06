package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSavedReplyUpdateInputBuilder {

    private String clientMutationId;
    private String name;
    private String content;
    private String id;

    private GitLabGroupSavedReplyUpdateInputBuilder() {}

    public static GitLabGroupSavedReplyUpdateInputBuilder builder() {
        return new GitLabGroupSavedReplyUpdateInputBuilder();
    }

    public static GitLabGroupSavedReplyUpdateInputBuilder builder(final GitLabGroupSavedReplyUpdateInput from) {
        return new GitLabGroupSavedReplyUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .content(from.content())
                .id(from.id());
    }

    public GitLabGroupSavedReplyUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSavedReplyUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupSavedReplyUpdateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabGroupSavedReplyUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabGroupSavedReplyUpdateInput build() {
        return new GitLabGroupSavedReplyUpdateInput(clientMutationId, name, content, id);
    }
}
