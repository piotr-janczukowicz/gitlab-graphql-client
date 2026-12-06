package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTodoRestoreManyInputBuilder {

    private String clientMutationId;
    private List<String> ids;

    private GitLabTodoRestoreManyInputBuilder() {}

    public static GitLabTodoRestoreManyInputBuilder builder() {
        return new GitLabTodoRestoreManyInputBuilder();
    }

    public static GitLabTodoRestoreManyInputBuilder builder(final GitLabTodoRestoreManyInput from) {
        return new GitLabTodoRestoreManyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids());
    }

    public GitLabTodoRestoreManyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoRestoreManyInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabTodoRestoreManyInput build() {
        return new GitLabTodoRestoreManyInput(clientMutationId, ids);
    }
}
