package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTodoDeleteManyInputBuilder {

    private String clientMutationId;
    private List<String> ids;

    private GitLabTodoDeleteManyInputBuilder() {}

    public static GitLabTodoDeleteManyInputBuilder builder() {
        return new GitLabTodoDeleteManyInputBuilder();
    }

    public static GitLabTodoDeleteManyInputBuilder builder(final GitLabTodoDeleteManyInput from) {
        return new GitLabTodoDeleteManyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids());
    }

    public GitLabTodoDeleteManyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoDeleteManyInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabTodoDeleteManyInput build() {
        return new GitLabTodoDeleteManyInput(clientMutationId, ids);
    }
}
