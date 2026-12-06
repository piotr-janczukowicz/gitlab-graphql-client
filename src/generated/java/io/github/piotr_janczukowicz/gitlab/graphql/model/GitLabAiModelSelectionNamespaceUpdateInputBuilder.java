package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiModelSelectionNamespaceUpdateInputBuilder {

    private String clientMutationId;
    private String groupId;
    private List<GitLabAiModelSelectionFeatures> features;
    private String offeredModelRef;

    private GitLabAiModelSelectionNamespaceUpdateInputBuilder() {}

    public static GitLabAiModelSelectionNamespaceUpdateInputBuilder builder() {
        return new GitLabAiModelSelectionNamespaceUpdateInputBuilder();
    }

    public static GitLabAiModelSelectionNamespaceUpdateInputBuilder builder(final GitLabAiModelSelectionNamespaceUpdateInput from) {
        return new GitLabAiModelSelectionNamespaceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupId(from.groupId())
                .features(from.features())
                .offeredModelRef(from.offeredModelRef());
    }

    public GitLabAiModelSelectionNamespaceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiModelSelectionNamespaceUpdateInputBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabAiModelSelectionNamespaceUpdateInputBuilder features(final List<GitLabAiModelSelectionFeatures> features) {
        this.features = features;
        return this;
    }

    public GitLabAiModelSelectionNamespaceUpdateInputBuilder offeredModelRef(final String offeredModelRef) {
        this.offeredModelRef = offeredModelRef;
        return this;
    }

    public GitLabAiModelSelectionNamespaceUpdateInput build() {
        return new GitLabAiModelSelectionNamespaceUpdateInput(clientMutationId, groupId, features, offeredModelRef);
    }
}
