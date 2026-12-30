package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoSettingsUpdateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDuoSettingsUpdateInput input =
                GitLabDuoSettingsUpdateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDuoSettingsUpdateInput input = GitLabDuoSettingsUpdateInputBuilder.builder()
                .clientMutationId("x")
                .aiGatewayUrl("x")
                .aiGatewayTimeoutSeconds(1)
                .duoAgentPlatformServiceUrl("x")
                .selfHostedDuoAgentPlatformServiceSecure(true)
                .duoCoreFeaturesEnabled(true)
                .duoCliEnabled(true)
                .duoProjectMemoryEnabled(true)
                .includeRecommendedAllowed(true)
                .allowAllUnixSockets(true)
                .allowProjectExtension(true)
                .requireSandbox(true)
                .autoModelRoutingEnabled(true)
                .webSearchEnabled(true)
                .minimumAccessLevelExecute(GitLabAccessLevelEnum.NO_ACCESS)
                .minimumAccessLevelExecuteAsync(GitLabAccessLevelEnum.NO_ACCESS)
                .minimumAccessLevelManage(GitLabAccessLevelEnum.NO_ACCESS)
                .minimumAccessLevelEnableOnProjects(GitLabAccessLevelEnum.NO_ACCESS)
                .claudeOauthApplicationId(OptionalNull.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("aiGatewayUrl", "x"),
                        entry("aiGatewayTimeoutSeconds", 1),
                        entry("duoAgentPlatformServiceUrl", "x"),
                        entry("selfHostedDuoAgentPlatformServiceSecure", true),
                        entry("duoCoreFeaturesEnabled", true),
                        entry("duoCliEnabled", true),
                        entry("duoProjectMemoryEnabled", true),
                        entry("includeRecommendedAllowed", true),
                        entry("allowAllUnixSockets", true),
                        entry("allowProjectExtension", true),
                        entry("requireSandbox", true),
                        entry("autoModelRoutingEnabled", true),
                        entry("webSearchEnabled", true),
                        entry("minimumAccessLevelExecute", "NO_ACCESS"),
                        entry("minimumAccessLevelExecuteAsync", "NO_ACCESS"),
                        entry("minimumAccessLevelManage", "NO_ACCESS"),
                        entry("minimumAccessLevelEnableOnProjects", "NO_ACCESS"),
                        entry("claudeOauthApplicationId", "x"));
    }

    @Test
    void toVariable_shouldSendNull_whenClaudeOauthApplicationIdIsExplicitlyNull() {
        final GitLabDuoSettingsUpdateInput input = GitLabDuoSettingsUpdateInputBuilder.builder()
                .claudeOauthApplicationId(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("claudeOauthApplicationId", null);
    }
}
