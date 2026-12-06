package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabTodoUnsnoozeManyInputBuilder {

    private String clientMutationId;
    private List<String> ids;

    private GitLabTodoUnsnoozeManyInputBuilder() {}

    public static GitLabTodoUnsnoozeManyInputBuilder builder() {
        return new GitLabTodoUnsnoozeManyInputBuilder();
    }

    public static GitLabTodoUnsnoozeManyInputBuilder builder(final GitLabTodoUnsnoozeManyInput from) {
        return new GitLabTodoUnsnoozeManyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids());
    }

    public GitLabTodoUnsnoozeManyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoUnsnoozeManyInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabTodoUnsnoozeManyInput build() {
        return new GitLabTodoUnsnoozeManyInput(clientMutationId, ids);
    }
}
