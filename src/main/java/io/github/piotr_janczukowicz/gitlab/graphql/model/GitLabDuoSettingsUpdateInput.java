package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabDuoSettingsUpdateInput(
        @Nullable String clientMutationId,
        @Nullable String aiGatewayUrl,
        @Nullable Integer aiGatewayTimeoutSeconds,
        @Nullable String duoAgentPlatformServiceUrl,
        @Nullable Boolean selfHostedDuoAgentPlatformServiceSecure,
        @Nullable Boolean duoCoreFeaturesEnabled,
        @Experimental @Nullable Boolean duoCliEnabled,
        @Experimental @Nullable Boolean duoProjectMemoryEnabled,
        @Experimental @Nullable Boolean includeRecommendedAllowed,
        @Experimental @Nullable Boolean allowAllUnixSockets,
        @Experimental @Nullable Boolean allowProjectExtension,
        @Nullable Boolean requireSandbox,
        @Experimental @Nullable Boolean autoModelRoutingEnabled,
        @Experimental @Nullable Boolean webSearchEnabled,
        @Experimental @Nullable GitLabAccessLevelEnum minimumAccessLevelExecute,
        @Experimental @Nullable GitLabAccessLevelEnum minimumAccessLevelExecuteAsync,
        @Experimental @Nullable GitLabAccessLevelEnum minimumAccessLevelManage,
        @Experimental @Nullable GitLabAccessLevelEnum minimumAccessLevelEnableOnProjects,
        @Experimental @Nullable OptionalNull<String> claudeOauthApplicationId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("aiGatewayUrl", aiGatewayUrl)
                .value("aiGatewayTimeoutSeconds", aiGatewayTimeoutSeconds)
                .value("duoAgentPlatformServiceUrl", duoAgentPlatformServiceUrl)
                .value("selfHostedDuoAgentPlatformServiceSecure", selfHostedDuoAgentPlatformServiceSecure)
                .value("duoCoreFeaturesEnabled", duoCoreFeaturesEnabled)
                .value("duoCliEnabled", duoCliEnabled)
                .value("duoProjectMemoryEnabled", duoProjectMemoryEnabled)
                .value("includeRecommendedAllowed", includeRecommendedAllowed)
                .value("allowAllUnixSockets", allowAllUnixSockets)
                .value("allowProjectExtension", allowProjectExtension)
                .value("requireSandbox", requireSandbox)
                .value("autoModelRoutingEnabled", autoModelRoutingEnabled)
                .value("webSearchEnabled", webSearchEnabled)
                .value("minimumAccessLevelExecute", minimumAccessLevelExecute, GitLabAccessLevelEnum::value)
                .value("minimumAccessLevelExecuteAsync", minimumAccessLevelExecuteAsync, GitLabAccessLevelEnum::value)
                .value("minimumAccessLevelManage", minimumAccessLevelManage, GitLabAccessLevelEnum::value)
                .value(
                        "minimumAccessLevelEnableOnProjects",
                        minimumAccessLevelEnableOnProjects,
                        GitLabAccessLevelEnum::value)
                .clearable("claudeOauthApplicationId", claudeOauthApplicationId)
                .build();
    }
}
