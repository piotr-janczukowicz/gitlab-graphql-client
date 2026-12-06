package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiFeatureSettingsFilterBuilder {

    private String selfHostedModelId;

    private GitLabQueryAiFeatureSettingsFilterBuilder() {}

    public static GitLabQueryAiFeatureSettingsFilterBuilder builder() {
        return new GitLabQueryAiFeatureSettingsFilterBuilder();
    }

    public static GitLabQueryAiFeatureSettingsFilterBuilder builder(final GitLabQueryAiFeatureSettingsFilter from) {
        return new GitLabQueryAiFeatureSettingsFilterBuilder()
                .selfHostedModelId(from.selfHostedModelId());
    }

    public GitLabQueryAiFeatureSettingsFilterBuilder selfHostedModelId(final String selfHostedModelId) {
        this.selfHostedModelId = selfHostedModelId;
        return this;
    }

    public GitLabQueryAiFeatureSettingsFilter build() {
        return new GitLabQueryAiFeatureSettingsFilter(selfHostedModelId);
    }
}
