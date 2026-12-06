package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRefreshStandardsAdherenceChecksInputBuilder {

    private String clientMutationId;
    private String groupPath;

    private GitLabRefreshStandardsAdherenceChecksInputBuilder() {}

    public static GitLabRefreshStandardsAdherenceChecksInputBuilder builder() {
        return new GitLabRefreshStandardsAdherenceChecksInputBuilder();
    }

    public static GitLabRefreshStandardsAdherenceChecksInputBuilder builder(final GitLabRefreshStandardsAdherenceChecksInput from) {
        return new GitLabRefreshStandardsAdherenceChecksInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath());
    }

    public GitLabRefreshStandardsAdherenceChecksInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabRefreshStandardsAdherenceChecksInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabRefreshStandardsAdherenceChecksInput build() {
        return new GitLabRefreshStandardsAdherenceChecksInput(clientMutationId, groupPath);
    }
}
