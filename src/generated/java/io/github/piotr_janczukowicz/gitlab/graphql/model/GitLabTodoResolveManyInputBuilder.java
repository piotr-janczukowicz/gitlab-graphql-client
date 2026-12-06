package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTodoResolveManyInputBuilder {

    private String clientMutationId;
    private List<String> ids;

    private GitLabTodoResolveManyInputBuilder() {}

    public static GitLabTodoResolveManyInputBuilder builder() {
        return new GitLabTodoResolveManyInputBuilder();
    }

    public static GitLabTodoResolveManyInputBuilder builder(final GitLabTodoResolveManyInput from) {
        return new GitLabTodoResolveManyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids());
    }

    public GitLabTodoResolveManyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoResolveManyInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabTodoResolveManyInput build() {
        return new GitLabTodoResolveManyInput(clientMutationId, ids);
    }
}
