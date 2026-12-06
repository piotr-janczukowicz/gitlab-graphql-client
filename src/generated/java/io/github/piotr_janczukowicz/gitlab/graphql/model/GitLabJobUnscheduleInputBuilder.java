package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJobUnscheduleInputBuilder {

    private String clientMutationId;
    private String id;

    private GitLabJobUnscheduleInputBuilder() {}

    public static GitLabJobUnscheduleInputBuilder builder() {
        return new GitLabJobUnscheduleInputBuilder();
    }

    public static GitLabJobUnscheduleInputBuilder builder(final GitLabJobUnscheduleInput from) {
        return new GitLabJobUnscheduleInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitLabJobUnscheduleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabJobUnscheduleInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabJobUnscheduleInput build() {
        return new GitLabJobUnscheduleInput(clientMutationId, id);
    }
}
