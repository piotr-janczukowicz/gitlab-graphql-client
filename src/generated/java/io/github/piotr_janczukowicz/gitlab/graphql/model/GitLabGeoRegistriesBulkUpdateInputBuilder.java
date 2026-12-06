package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGeoRegistriesBulkUpdateInputBuilder {

    private String clientMutationId;
    private GitLabGeoRegistryClass registryClass;
    private GitLabGeoRegistriesBulkAction action;
    private List<String> ids;
    private GitLabReplicationStateEnum replicationState;
    private GitLabVerificationStateEnum verificationState;

    private GitLabGeoRegistriesBulkUpdateInputBuilder() {}

    public static GitLabGeoRegistriesBulkUpdateInputBuilder builder() {
        return new GitLabGeoRegistriesBulkUpdateInputBuilder();
    }

    public static GitLabGeoRegistriesBulkUpdateInputBuilder builder(final GitLabGeoRegistriesBulkUpdateInput from) {
        return new GitLabGeoRegistriesBulkUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .registryClass(from.registryClass())
                .action(from.action())
                .ids(from.ids())
                .replicationState(from.replicationState())
                .verificationState(from.verificationState());
    }

    public GitLabGeoRegistriesBulkUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabGeoRegistriesBulkUpdateInputBuilder registryClass(final GitLabGeoRegistryClass registryClass) {
        this.registryClass = registryClass;
        return this;
    }

    public GitLabGeoRegistriesBulkUpdateInputBuilder action(final GitLabGeoRegistriesBulkAction action) {
        this.action = action;
        return this;
    }

    public GitLabGeoRegistriesBulkUpdateInputBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGeoRegistriesBulkUpdateInputBuilder replicationState(final GitLabReplicationStateEnum replicationState) {
        this.replicationState = replicationState;
        return this;
    }

    public GitLabGeoRegistriesBulkUpdateInputBuilder verificationState(final GitLabVerificationStateEnum verificationState) {
        this.verificationState = verificationState;
        return this;
    }

    public GitLabGeoRegistriesBulkUpdateInput build() {
        return new GitLabGeoRegistriesBulkUpdateInput(clientMutationId, registryClass, action, ids, replicationState, verificationState);
    }
}
