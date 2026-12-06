package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabTodoDeleteAllDoneInputBuilder {

    private String clientMutationId;
    private Instant updatedBefore;

    private GitLabTodoDeleteAllDoneInputBuilder() {}

    public static GitLabTodoDeleteAllDoneInputBuilder builder() {
        return new GitLabTodoDeleteAllDoneInputBuilder();
    }

    public static GitLabTodoDeleteAllDoneInputBuilder builder(final GitLabTodoDeleteAllDoneInput from) {
        return new GitLabTodoDeleteAllDoneInputBuilder()
                .clientMutationId(from.clientMutationId())
                .updatedBefore(from.updatedBefore());
    }

    public GitLabTodoDeleteAllDoneInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoDeleteAllDoneInputBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabTodoDeleteAllDoneInput build() {
        return new GitLabTodoDeleteAllDoneInput(clientMutationId, updatedBefore);
    }
}
