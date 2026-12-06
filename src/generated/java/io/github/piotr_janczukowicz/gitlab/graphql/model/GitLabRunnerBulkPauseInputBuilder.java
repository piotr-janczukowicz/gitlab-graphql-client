package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabRunnerBulkPauseInputBuilder {

    private String clientMutationId;
    private List<String> ids;
    private Boolean paused;

    private GitLabRunnerBulkPauseInputBuilder() {}

    public static GitLabRunnerBulkPauseInputBuilder builder() {
        return new GitLabRunnerBulkPauseInputBuilder();
    }

    public static GitLabRunnerBulkPauseInputBuilder builder(final GitLabRunnerBulkPauseInput from) {
        return new GitLabRunnerBulkPauseInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids())
                .paused(from.paused());
    }

    public GitLabRunnerBulkPauseInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRunnerBulkPauseInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabRunnerBulkPauseInputBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabRunnerBulkPauseInput build() {
        return new GitLabRunnerBulkPauseInput(clientMutationId, ids, paused);
    }
}
