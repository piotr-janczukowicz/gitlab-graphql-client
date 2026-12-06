package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNamespaceCiCdSettingsUpdateInputBuilder {

    private String clientMutationId;
    private Boolean allowStaleRunnerPruning;
    private String fullPath;

    private GitLabNamespaceCiCdSettingsUpdateInputBuilder() {}

    public static GitLabNamespaceCiCdSettingsUpdateInputBuilder builder() {
        return new GitLabNamespaceCiCdSettingsUpdateInputBuilder();
    }

    public static GitLabNamespaceCiCdSettingsUpdateInputBuilder builder(final GitLabNamespaceCiCdSettingsUpdateInput from) {
        return new GitLabNamespaceCiCdSettingsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .allowStaleRunnerPruning(from.allowStaleRunnerPruning())
                .fullPath(from.fullPath());
    }

    public GitLabNamespaceCiCdSettingsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabNamespaceCiCdSettingsUpdateInputBuilder allowStaleRunnerPruning(final Boolean allowStaleRunnerPruning) {
        this.allowStaleRunnerPruning = allowStaleRunnerPruning;
        return this;
    }

    public GitLabNamespaceCiCdSettingsUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabNamespaceCiCdSettingsUpdateInput build() {
        return new GitLabNamespaceCiCdSettingsUpdateInput(clientMutationId, allowStaleRunnerPruning, fullPath);
    }
}
