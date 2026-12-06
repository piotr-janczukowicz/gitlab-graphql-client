package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemResumeWorkplanInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabWorkItemResumeWorkplanInputBuilder() {}

    public static GitLabWorkItemResumeWorkplanInputBuilder builder() {
        return new GitLabWorkItemResumeWorkplanInputBuilder();
    }

    public static GitLabWorkItemResumeWorkplanInputBuilder builder(final GitLabWorkItemResumeWorkplanInput from) {
        return new GitLabWorkItemResumeWorkplanInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabWorkItemResumeWorkplanInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemResumeWorkplanInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemResumeWorkplanInput build() {
        return new GitLabWorkItemResumeWorkplanInput(clientMutationId, id);
    }
}
