package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder {

    private String clientMutationId;
    private GitLabAiFeatures feature;
    private Boolean allowlistEnabled;
    private List<String> allowlistModelRefs;

    private GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder() {}

    public static GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder builder() {
        return new GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder();
    }

    public static GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder builder(final GitLabAiFeatureSettingModelAllowlistUpdateInput from) {
        return new GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .feature(from.feature())
                .allowlistEnabled(from.allowlistEnabled())
                .allowlistModelRefs(from.allowlistModelRefs());
    }

    public GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder feature(final GitLabAiFeatures feature) {
        this.feature = feature;
        return this;
    }

    public GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder allowlistEnabled(final Boolean allowlistEnabled) {
        this.allowlistEnabled = allowlistEnabled;
        return this;
    }

    public GitLabAiFeatureSettingModelAllowlistUpdateInputBuilder allowlistModelRefs(final List<String> allowlistModelRefs) {
        this.allowlistModelRefs = allowlistModelRefs;
        return this;
    }

    public GitLabAiFeatureSettingModelAllowlistUpdateInput build() {
        return new GitLabAiFeatureSettingModelAllowlistUpdateInput(clientMutationId, feature, allowlistEnabled, allowlistModelRefs);
    }
}
