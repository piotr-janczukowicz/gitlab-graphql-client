package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupSavedReplyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String content;
    private String groupId;

    private GitLabGroupSavedReplyCreateInputBuilder() {}

    public static GitLabGroupSavedReplyCreateInputBuilder builder() {
        return new GitLabGroupSavedReplyCreateInputBuilder();
    }

    public static GitLabGroupSavedReplyCreateInputBuilder builder(final GitLabGroupSavedReplyCreateInput from) {
        return new GitLabGroupSavedReplyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .content(from.content())
                .groupId(from.groupId());
    }

    public GitLabGroupSavedReplyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGroupSavedReplyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupSavedReplyCreateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabGroupSavedReplyCreateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupSavedReplyCreateInput build() {
        return new GitLabGroupSavedReplyCreateInput(clientMutationId, name, content, groupId);
    }
}
