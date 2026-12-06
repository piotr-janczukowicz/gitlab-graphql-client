package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBulkRunnerDeleteInputBuilder {

    private String clientMutationId;
    private List<String> ids;

    private GitLabBulkRunnerDeleteInputBuilder() {}

    public static GitLabBulkRunnerDeleteInputBuilder builder() {
        return new GitLabBulkRunnerDeleteInputBuilder();
    }

    public static GitLabBulkRunnerDeleteInputBuilder builder(final GitLabBulkRunnerDeleteInput from) {
        return new GitLabBulkRunnerDeleteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ids(from.ids());
    }

    public GitLabBulkRunnerDeleteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBulkRunnerDeleteInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabBulkRunnerDeleteInput build() {
        return new GitLabBulkRunnerDeleteInput(clientMutationId, ids);
    }
}
