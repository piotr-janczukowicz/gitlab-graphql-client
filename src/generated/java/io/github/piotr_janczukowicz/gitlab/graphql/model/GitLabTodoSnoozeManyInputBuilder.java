package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabTodoSnoozeManyInputBuilder {

    private String clientMutationId;
    private List<String> ids;
    private Instant snoozeUntil;

    private GitLabTodoSnoozeManyInputBuilder() {}

    public static GitLabTodoSnoozeManyInputBuilder builder() {
        return new GitLabTodoSnoozeManyInputBuilder();
    }

    public static GitLabTodoSnoozeManyInputBuilder builder(final GitLabTodoSnoozeManyInput from) {
        return new GitLabTodoSnoozeManyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids())
                .snoozeUntil(from.snoozeUntil());
    }

    public GitLabTodoSnoozeManyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoSnoozeManyInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabTodoSnoozeManyInputBuilder snoozeUntil(final Instant snoozeUntil) {
        this.snoozeUntil = snoozeUntil;
        return this;
    }

    public GitLabTodoSnoozeManyInput build() {
        return new GitLabTodoSnoozeManyInput(clientMutationId, ids, snoozeUntil);
    }
}
