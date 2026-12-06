package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabEnvironmentUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String description,
        @Nullable String externalUrl,
        @Nullable GitLabDeploymentTier tier,
        @Nullable String clusterAgentId,
        @Nullable String kubernetesNamespace,
        @Nullable String fluxResourcePath,
        @Nullable GitLabAutoStopSetting autoStopSetting) {
    public GitLabEnvironmentUpdateInput {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("description", description)
                .value("externalUrl", externalUrl)
                .value("tier", tier, GitLabDeploymentTier::value)
                .value("clusterAgentId", clusterAgentId)
                .value("kubernetesNamespace", kubernetesNamespace)
                .value("fluxResourcePath", fluxResourcePath)
                .value("autoStopSetting", autoStopSetting, GitLabAutoStopSetting::value)
                .build();
    }
}
