package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder {

    private String clientMutationId;
    private String groupId;
    private GitLabAiFeatures feature;
    private Boolean allowlistEnabled;
    private List<String> allowlistModelRefs;

    private GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder() {}

    public static GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder builder() {
        return new GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder();
    }

    public static GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder builder(final GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput from) {
        return new GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId())
                .feature(from.feature())
                .allowlistEnabled(from.allowlistEnabled())
                .allowlistModelRefs(from.allowlistModelRefs());
    }

    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder feature(final GitLabAiFeatures feature) {
        this.feature = feature;
        return this;
    }

    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder allowlistEnabled(final Boolean allowlistEnabled) {
        this.allowlistEnabled = allowlistEnabled;
        return this;
    }

    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInputBuilder allowlistModelRefs(final List<String> allowlistModelRefs) {
        this.allowlistModelRefs = allowlistModelRefs;
        return this;
    }

    public GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput build() {
        return new GitLabAiModelSelectionNamespaceModelAllowlistUpdateInput(clientMutationId, groupId, feature, allowlistEnabled, allowlistModelRefs);
    }
}
