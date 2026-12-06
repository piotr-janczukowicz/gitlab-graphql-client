package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabLifecycleCreateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String name;
    private List<GitLabWorkItemStatusInput> statuses;
    private Integer defaultOpenStatusIndex;
    private Integer defaultClosedStatusIndex;
    private Integer defaultDuplicateStatusIndex;

    private GitLabLifecycleCreateInputBuilder() {}

    public static GitLabLifecycleCreateInputBuilder builder() {
        return new GitLabLifecycleCreateInputBuilder();
    }

    public static GitLabLifecycleCreateInputBuilder builder(final GitLabLifecycleCreateInput from) {
        return new GitLabLifecycleCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .name(from.name())
                .statuses(from.statuses())
                .defaultOpenStatusIndex(from.defaultOpenStatusIndex())
                .defaultClosedStatusIndex(from.defaultClosedStatusIndex())
                .defaultDuplicateStatusIndex(from.defaultDuplicateStatusIndex());
    }

    public GitLabLifecycleCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabLifecycleCreateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabLifecycleCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabLifecycleCreateInputBuilder statuses(final List<GitLabWorkItemStatusInput> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabLifecycleCreateInputBuilder defaultOpenStatusIndex(final Integer defaultOpenStatusIndex) {
        this.defaultOpenStatusIndex = defaultOpenStatusIndex;
        return this;
    }

    public GitLabLifecycleCreateInputBuilder defaultClosedStatusIndex(final Integer defaultClosedStatusIndex) {
        this.defaultClosedStatusIndex = defaultClosedStatusIndex;
        return this;
    }

    public GitLabLifecycleCreateInputBuilder defaultDuplicateStatusIndex(final Integer defaultDuplicateStatusIndex) {
        this.defaultDuplicateStatusIndex = defaultDuplicateStatusIndex;
        return this;
    }

    public GitLabLifecycleCreateInput build() {
        return new GitLabLifecycleCreateInput(clientMutationId, namespacePath, name, statuses, defaultOpenStatusIndex, defaultClosedStatusIndex, defaultDuplicateStatusIndex);
    }
}
