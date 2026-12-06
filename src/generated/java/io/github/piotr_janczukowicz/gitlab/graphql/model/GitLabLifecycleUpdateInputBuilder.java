package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabLifecycleUpdateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String id;
    private String name;
    private List<GitLabWorkItemStatusInput> statuses;
    private Integer defaultOpenStatusIndex;
    private Integer defaultClosedStatusIndex;
    private Integer defaultDuplicateStatusIndex;
    private List<GitLabStatusMappingInput> statusMappings;

    private GitLabLifecycleUpdateInputBuilder() {}

    public static GitLabLifecycleUpdateInputBuilder builder() {
        return new GitLabLifecycleUpdateInputBuilder();
    }

    public static GitLabLifecycleUpdateInputBuilder builder(final GitLabLifecycleUpdateInput from) {
        return new GitLabLifecycleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .id(from.id())
                .name(from.name())
                .statuses(from.statuses())
                .defaultOpenStatusIndex(from.defaultOpenStatusIndex())
                .defaultClosedStatusIndex(from.defaultClosedStatusIndex())
                .defaultDuplicateStatusIndex(from.defaultDuplicateStatusIndex())
                .statusMappings(from.statusMappings());
    }

    public GitLabLifecycleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder statuses(final List<GitLabWorkItemStatusInput> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder defaultOpenStatusIndex(final Integer defaultOpenStatusIndex) {
        this.defaultOpenStatusIndex = defaultOpenStatusIndex;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder defaultClosedStatusIndex(final Integer defaultClosedStatusIndex) {
        this.defaultClosedStatusIndex = defaultClosedStatusIndex;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder defaultDuplicateStatusIndex(final Integer defaultDuplicateStatusIndex) {
        this.defaultDuplicateStatusIndex = defaultDuplicateStatusIndex;
        return this;
    }

    public GitLabLifecycleUpdateInputBuilder statusMappings(final List<GitLabStatusMappingInput> statusMappings) {
        this.statusMappings = statusMappings;
        return this;
    }

    public GitLabLifecycleUpdateInput build() {
        return new GitLabLifecycleUpdateInput(clientMutationId, namespacePath, id, name, statuses, defaultOpenStatusIndex, defaultClosedStatusIndex, defaultDuplicateStatusIndex, statusMappings);
    }
}
