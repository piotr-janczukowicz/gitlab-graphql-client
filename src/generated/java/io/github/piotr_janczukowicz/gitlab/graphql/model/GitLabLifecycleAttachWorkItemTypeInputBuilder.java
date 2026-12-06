package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabLifecycleAttachWorkItemTypeInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String workItemTypeId;
    private String lifecycleId;
    private List<GitLabStatusMappingInput> statusMappings;

    private GitLabLifecycleAttachWorkItemTypeInputBuilder() {}

    public static GitLabLifecycleAttachWorkItemTypeInputBuilder builder() {
        return new GitLabLifecycleAttachWorkItemTypeInputBuilder();
    }

    public static GitLabLifecycleAttachWorkItemTypeInputBuilder builder(final GitLabLifecycleAttachWorkItemTypeInput from) {
        return new GitLabLifecycleAttachWorkItemTypeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .workItemTypeId(from.workItemTypeId())
                .lifecycleId(from.lifecycleId())
                .statusMappings(from.statusMappings());
    }

    public GitLabLifecycleAttachWorkItemTypeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLifecycleAttachWorkItemTypeInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabLifecycleAttachWorkItemTypeInputBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabLifecycleAttachWorkItemTypeInputBuilder lifecycleId(final String lifecycleId) {
        this.lifecycleId = lifecycleId;
        return this;
    }

    public GitLabLifecycleAttachWorkItemTypeInputBuilder statusMappings(final List<GitLabStatusMappingInput> statusMappings) {
        this.statusMappings = statusMappings;
        return this;
    }

    public GitLabLifecycleAttachWorkItemTypeInput build() {
        return new GitLabLifecycleAttachWorkItemTypeInput(clientMutationId, namespacePath, workItemTypeId, lifecycleId, statusMappings);
    }
}
