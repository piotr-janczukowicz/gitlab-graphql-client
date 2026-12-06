package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabAiFeatureSettingUpdateInputBuilder {

    private String clientMutationId;
    private List<GitLabAiFeatures> features;
    private GitLabAiFeatureProviders provider;
    private String aiSelfHostedModelId;
    private String offeredModelRef;

    private GitLabAiFeatureSettingUpdateInputBuilder() {}

    public static GitLabAiFeatureSettingUpdateInputBuilder builder() {
        return new GitLabAiFeatureSettingUpdateInputBuilder();
    }

    public static GitLabAiFeatureSettingUpdateInputBuilder builder(final GitLabAiFeatureSettingUpdateInput from) {
        return new GitLabAiFeatureSettingUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .features(from.features())
                .provider(from.provider())
                .aiSelfHostedModelId(from.aiSelfHostedModelId())
                .offeredModelRef(from.offeredModelRef());
    }

    public GitLabAiFeatureSettingUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiFeatureSettingUpdateInputBuilder features(final List<GitLabAiFeatures> features) {
        this.features = features;
        return this;
    }

    public GitLabAiFeatureSettingUpdateInputBuilder provider(final GitLabAiFeatureProviders provider) {
        this.provider = provider;
        return this;
    }

    public GitLabAiFeatureSettingUpdateInputBuilder aiSelfHostedModelId(final String aiSelfHostedModelId) {
        this.aiSelfHostedModelId = aiSelfHostedModelId;
        return this;
    }

    public GitLabAiFeatureSettingUpdateInputBuilder offeredModelRef(final String offeredModelRef) {
        this.offeredModelRef = offeredModelRef;
        return this;
    }

    public GitLabAiFeatureSettingUpdateInput build() {
        return new GitLabAiFeatureSettingUpdateInput(clientMutationId, features, provider, aiSelfHostedModelId, offeredModelRef);
    }
}
