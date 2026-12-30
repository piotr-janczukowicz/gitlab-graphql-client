package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiModelBoundaryBlockedModelInputBuilder {

    private String baseModel;
    private GitLabAiModelBoundaryBlockReason reason;

    private GitLabAiModelBoundaryBlockedModelInputBuilder() {}

    public static GitLabAiModelBoundaryBlockedModelInputBuilder builder() {
        return new GitLabAiModelBoundaryBlockedModelInputBuilder();
    }

    public static GitLabAiModelBoundaryBlockedModelInputBuilder builder(final GitLabAiModelBoundaryBlockedModelInput from) {
        return new GitLabAiModelBoundaryBlockedModelInputBuilder()
                .baseModel(from.baseModel())
                .reason(from.reason());
    }

    public GitLabAiModelBoundaryBlockedModelInputBuilder baseModel(final String baseModel) {
        this.baseModel = baseModel;
        return this;
    }

    public GitLabAiModelBoundaryBlockedModelInputBuilder reason(final GitLabAiModelBoundaryBlockReason reason) {
        this.reason = reason;
        return this;
    }

    public GitLabAiModelBoundaryBlockedModelInput build() {
        return new GitLabAiModelBoundaryBlockedModelInput(baseModel, reason);
    }
}
