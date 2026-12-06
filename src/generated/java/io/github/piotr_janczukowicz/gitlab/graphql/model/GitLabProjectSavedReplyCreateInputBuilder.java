package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSavedReplyCreateInputBuilder {

    private String clientMutationId;
    private String name;
    private String content;
    private String projectId;

    private GitLabProjectSavedReplyCreateInputBuilder() {}

    public static GitLabProjectSavedReplyCreateInputBuilder builder() {
        return new GitLabProjectSavedReplyCreateInputBuilder();
    }

    public static GitLabProjectSavedReplyCreateInputBuilder builder(final GitLabProjectSavedReplyCreateInput from) {
        return new GitLabProjectSavedReplyCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .content(from.content())
                .projectId(from.projectId());
    }

    public GitLabProjectSavedReplyCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectSavedReplyCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectSavedReplyCreateInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectSavedReplyCreateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectSavedReplyCreateInput build() {
        return new GitLabProjectSavedReplyCreateInput(clientMutationId, name, content, projectId);
    }
}
