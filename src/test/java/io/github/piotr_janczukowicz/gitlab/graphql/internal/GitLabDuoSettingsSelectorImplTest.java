package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiGatewayTimeoutSeconds\":1" + "," + "\"aiGatewayUrl\":\"x\"" + ","
            + "\"allowAllUnixSockets\":true" + "," + "\"allowProjectExtension\":true" + ","
            + "\"claudeOauthApplicationId\":\"x\"" + "," + "\"duoAgentPlatformServiceUrl\":\"x\"" + ","
            + "\"duoCliEnabled\":true" + "," + "\"duoCoreFeaturesEnabled\":true" + ","
            + "\"duoProjectMemoryEnabled\":true" + "," + "\"includeRecommendedAllowed\":true" + ","
            + "\"minimumAccessLevelEnableOnProjects\":\"NO_ACCESS\"" + ","
            + "\"minimumAccessLevelExecute\":\"NO_ACCESS\"" + "," + "\"minimumAccessLevelExecuteAsync\":\"NO_ACCESS\""
            + "," + "\"minimumAccessLevelManage\":\"NO_ACCESS\"" + "," + "\"requireSandbox\":true" + ","
            + "\"selfHostedDuoAgentPlatformServiceSecure\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"webSearchEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDuoSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiGatewayTimeoutSeconds());
        values.add(selector.aiGatewayUrl());
        values.add(selector.allowAllUnixSockets());
        values.add(selector.allowProjectExtension());
        values.add(selector.claudeOauthApplicationId());
        values.add(selector.duoAgentPlatformServiceUrl());
        values.add(selector.duoCliEnabled());
        values.add(selector.duoCoreFeaturesEnabled());
        values.add(selector.duoProjectMemoryEnabled());
        values.add(selector.includeRecommendedAllowed());
        values.add(selector.minimumAccessLevelEnableOnProjects());
        values.add(selector.minimumAccessLevelExecute());
        values.add(selector.minimumAccessLevelExecuteAsync());
        values.add(selector.minimumAccessLevelManage());
        values.add(selector.requireSandbox());
        values.add(selector.selfHostedDuoAgentPlatformServiceSecure());
        values.add(selector.updatedAt());
        values.add(selector.webSearchEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDuoSettingsSelectorImpl::new, GitLabDuoSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        "x",
                        true,
                        true,
                        "x",
                        "x",
                        true,
                        true,
                        true,
                        true,
                        GitLabAccessLevelEnum.NO_ACCESS,
                        GitLabAccessLevelEnum.NO_ACCESS,
                        GitLabAccessLevelEnum.NO_ACCESS,
                        GitLabAccessLevelEnum.NO_ACCESS,
                        true,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true);
    }
}
