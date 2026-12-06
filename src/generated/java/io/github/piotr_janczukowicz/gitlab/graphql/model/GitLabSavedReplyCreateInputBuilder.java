package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSavedReplyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String content;

    private GitLabSavedReplyCreateInputBuilder() {}

    public static GitLabSavedReplyCreateInputBuilder builder() {
        return new GitLabSavedReplyCreateInputBuilder();
    }

    public static GitLabSavedReplyCreateInputBuilder builder(final GitLabSavedReplyCreateInput from) {
        return new GitLabSavedReplyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .content(from.content());
    }

    public GitLabSavedReplyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSavedReplyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSavedReplyCreateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabSavedReplyCreateInput build() {
        return new GitLabSavedReplyCreateInput(clientMutationId, name, content);
    }
}
