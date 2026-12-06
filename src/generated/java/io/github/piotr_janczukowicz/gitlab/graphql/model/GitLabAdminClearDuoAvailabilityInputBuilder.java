package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdminClearDuoAvailabilityInputBuilder {

    private String clientMutationId;
    private String groupId;

    private GitLabAdminClearDuoAvailabilityInputBuilder() {}

    public static GitLabAdminClearDuoAvailabilityInputBuilder builder() {
        return new GitLabAdminClearDuoAvailabilityInputBuilder();
    }

    public static GitLabAdminClearDuoAvailabilityInputBuilder builder(final GitLabAdminClearDuoAvailabilityInput from) {
        return new GitLabAdminClearDuoAvailabilityInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId());
    }

    public GitLabAdminClearDuoAvailabilityInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAdminClearDuoAvailabilityInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAdminClearDuoAvailabilityInput build() {
        return new GitLabAdminClearDuoAvailabilityInput(clientMutationId, groupId);
    }
}
