package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkspaceVariableSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabWorkspaceSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"actualState\":\"x\"" + "," + "\"actualStateUpdatedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"clusterAgent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"deploymentResourceVersion\":1" + ","
                    + "\"desiredState\":\"x\"" + "," + "\"desiredStateUpdatedAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"devfile\":\"x\"" + "," + "\"devfilePath\":\"x\"" + "," + "\"devfileRef\":\"x\"" + ","
                    + "\"devfileWebUrl\":\"x\"" + "," + "\"editor\":\"x\"" + "," + "\"forceIncludeAllResources\":true"
                    + "," + "\"id\":\"x\"" + "," + "\"maxHoursBeforeTermination\":1" + "," + "\"name\":\"x\"" + ","
                    + "\"namespace\":\"x\"" + "," + "\"processedDevfile\":\"x\"" + "," + "\"projectId\":\"x\"" + ","
                    + "\"projectRef\":\"x\"" + "," + "\"respondedToAgentAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"url\":\"x\"" + ","
                    + "\"user\":{\"active\": true}" + ","
                    + "\"workspaceVariables\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"workspacesAgentConfigVersion\":1" + "}";

    private static List<Object> readWithArguments(final GitLabWorkspaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actualState());
        values.add(selector.actualStateUpdatedAt());
        values.add(selector.clusterAgent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.deploymentResourceVersion());
        values.add(selector.desiredState());
        values.add(selector.desiredStateUpdatedAt());
        values.add(selector.devfile());
        values.add(selector.devfilePath());
        values.add(selector.devfileRef());
        values.add(selector.devfileWebUrl());
        values.add(selector.editor());
        values.add(selector.forceIncludeAllResources());
        values.add(selector.id());
        values.add(selector.maxHoursBeforeTermination());
        values.add(selector.name());
        values.add(selector.namespace());
        values.add(selector.processedDevfile());
        values.add(selector.projectId());
        values.add(selector.projectRef());
        values.add(selector.respondedToAgentAt());
        values.add(selector.updatedAt());
        values.add(selector.url());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.workspaceVariables(Paging.first(1), GitLabWorkspaceVariableSelector::createdAt));
        values.add(selector.workspacesAgentConfigVersion());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkspaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWorkspaceSelectorImpl::new, GitLabWorkspaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        1,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1);
    }
}
