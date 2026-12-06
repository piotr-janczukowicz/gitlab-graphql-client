package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabTodoSnoozeInputBuilder {

    private String clientMutationId;
    private String id;
    private Instant snoozeUntil;

    private GitLabTodoSnoozeInputBuilder() {}

    public static GitLabTodoSnoozeInputBuilder builder() {
        return new GitLabTodoSnoozeInputBuilder();
    }

    public static GitLabTodoSnoozeInputBuilder builder(final GitLabTodoSnoozeInput from) {
        return new GitLabTodoSnoozeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .snoozeUntil(from.snoozeUntil());
    }

    public GitLabTodoSnoozeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabTodoSnoozeInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabTodoSnoozeInputBuilder snoozeUntil(final Instant snoozeUntil) {
        this.snoozeUntil = snoozeUntil;
        return this;
    }

    public GitLabTodoSnoozeInput build() {
        return new GitLabTodoSnoozeInput(clientMutationId, id, snoozeUntil);
    }
}
