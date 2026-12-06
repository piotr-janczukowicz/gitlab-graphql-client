package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemUserPreferenceUpdateInputBuilder {

    private String clientMutationId;
    private String namespacePath;
    private String workItemTypeId;
    private GitLabWorkItemSort sort;
    private GitLabJson displaySettings;

    private GitLabWorkItemUserPreferenceUpdateInputBuilder() {}

    public static GitLabWorkItemUserPreferenceUpdateInputBuilder builder() {
        return new GitLabWorkItemUserPreferenceUpdateInputBuilder();
    }

    public static GitLabWorkItemUserPreferenceUpdateInputBuilder builder(final GitLabWorkItemUserPreferenceUpdateInput from) {
        return new GitLabWorkItemUserPreferenceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .namespacePath(from.namespacePath())
                .workItemTypeId(from.workItemTypeId())
                .sort(from.sort())
                .displaySettings(from.displaySettings());
    }

    public GitLabWorkItemUserPreferenceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemUserPreferenceUpdateInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabWorkItemUserPreferenceUpdateInputBuilder workItemTypeId(final String workItemTypeId) {
        this.workItemTypeId = workItemTypeId;
        return this;
    }

    public GitLabWorkItemUserPreferenceUpdateInputBuilder sort(final GitLabWorkItemSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabWorkItemUserPreferenceUpdateInputBuilder displaySettings(final GitLabJson displaySettings) {
        this.displaySettings = displaySettings;
        return this;
    }

    public GitLabWorkItemUserPreferenceUpdateInput build() {
        return new GitLabWorkItemUserPreferenceUpdateInput(clientMutationId, namespacePath, workItemTypeId, sort, displaySettings);
    }
}
