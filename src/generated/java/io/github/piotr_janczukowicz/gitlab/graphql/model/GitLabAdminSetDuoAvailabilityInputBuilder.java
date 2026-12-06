package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdminSetDuoAvailabilityInputBuilder {

    private String clientMutationId;
    private String groupId;
    private GitLabDuoAvailability availability;
    private Boolean clearDescendants;

    private GitLabAdminSetDuoAvailabilityInputBuilder() {}

    public static GitLabAdminSetDuoAvailabilityInputBuilder builder() {
        return new GitLabAdminSetDuoAvailabilityInputBuilder();
    }

    public static GitLabAdminSetDuoAvailabilityInputBuilder builder(final GitLabAdminSetDuoAvailabilityInput from) {
        return new GitLabAdminSetDuoAvailabilityInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId())
                .availability(from.availability())
                .clearDescendants(from.clearDescendants());
    }

    public GitLabAdminSetDuoAvailabilityInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAdminSetDuoAvailabilityInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAdminSetDuoAvailabilityInputBuilder availability(final GitLabDuoAvailability availability) {
        this.availability = availability;
        return this;
    }

    public GitLabAdminSetDuoAvailabilityInputBuilder clearDescendants(final Boolean clearDescendants) {
        this.clearDescendants = clearDescendants;
        return this;
    }

    public GitLabAdminSetDuoAvailabilityInput build() {
        return new GitLabAdminSetDuoAvailabilityInput(clientMutationId, groupId, availability, clearDescendants);
    }
}
