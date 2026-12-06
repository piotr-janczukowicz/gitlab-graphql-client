package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemSettingsUpdateInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private Boolean customizableTypeVisibility;

    private GitLabWorkItemSettingsUpdateInputBuilder() {}

    public static GitLabWorkItemSettingsUpdateInputBuilder builder() {
        return new GitLabWorkItemSettingsUpdateInputBuilder();
    }

    public static GitLabWorkItemSettingsUpdateInputBuilder builder(final GitLabWorkItemSettingsUpdateInput from) {
        return new GitLabWorkItemSettingsUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .customizableTypeVisibility(from.customizableTypeVisibility());
    }

    public GitLabWorkItemSettingsUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabWorkItemSettingsUpdateInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabWorkItemSettingsUpdateInputBuilder customizableTypeVisibility(final Boolean customizableTypeVisibility) {
        this.customizableTypeVisibility = customizableTypeVisibility;
        return this;
    }

    public GitLabWorkItemSettingsUpdateInput build() {
        return new GitLabWorkItemSettingsUpdateInput(clientMutationId, fullPath, customizableTypeVisibility);
    }
}
