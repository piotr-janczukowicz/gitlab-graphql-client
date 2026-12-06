package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCdRolloutCreateInputBuilder {

    private String clientMutationId;
    private String organizationId;
    private String versionSetId;

    private GitLabCdRolloutCreateInputBuilder() {}

    public static GitLabCdRolloutCreateInputBuilder builder() {
        return new GitLabCdRolloutCreateInputBuilder();
    }

    public static GitLabCdRolloutCreateInputBuilder builder(final GitLabCdRolloutCreateInput from) {
        return new GitLabCdRolloutCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId())
                .versionSetId(from.versionSetId());
    }

    public GitLabCdRolloutCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCdRolloutCreateInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabCdRolloutCreateInputBuilder versionSetId(final String versionSetId) {
        this.versionSetId = versionSetId;
        return this;
    }

    public GitLabCdRolloutCreateInput build() {
        return new GitLabCdRolloutCreateInput(clientMutationId, organizationId, versionSetId);
    }
}
