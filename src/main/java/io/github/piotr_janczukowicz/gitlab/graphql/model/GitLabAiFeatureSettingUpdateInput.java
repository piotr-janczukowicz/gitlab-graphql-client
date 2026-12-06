package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiFeatureSettingUpdateInput(
        @Nullable String clientMutationId,
        List<GitLabAiFeatures> features,
        GitLabAiFeatureProviders provider,
        @Nullable String aiSelfHostedModelId,
        @Nullable String offeredModelRef) {
    public GitLabAiFeatureSettingUpdateInput {
        features = ListUtils.copyOf(features, "features");
        requireNonNull(provider, "provider");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("features", features, GitLabAiFeatures::value)
                .value("provider", provider, GitLabAiFeatureProviders::value)
                .value("aiSelfHostedModelId", aiSelfHostedModelId)
                .value("offeredModelRef", offeredModelRef)
                .build();
    }
}
