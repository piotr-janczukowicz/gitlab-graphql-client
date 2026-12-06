package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitUpdateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private Boolean enabled;

    private GitLabOrbitUpdateInputBuilder() {}

    public static GitLabOrbitUpdateInputBuilder builder() {
        return new GitLabOrbitUpdateInputBuilder();
    }

    public static GitLabOrbitUpdateInputBuilder builder(final GitLabOrbitUpdateInput from) {
        return new GitLabOrbitUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .enabled(from.enabled());
    }

    public GitLabOrbitUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOrbitUpdateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabOrbitUpdateInputBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabOrbitUpdateInput build() {
        return new GitLabOrbitUpdateInput(clientMutationId, groupPath, enabled);
    }
}
