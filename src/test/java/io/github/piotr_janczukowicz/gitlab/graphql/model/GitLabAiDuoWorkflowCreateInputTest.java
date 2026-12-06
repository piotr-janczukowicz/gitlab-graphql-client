package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiDuoWorkflowCreateInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiDuoWorkflowCreateInput input =
                GitLabAiDuoWorkflowCreateInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiDuoWorkflowCreateInput input = GitLabAiDuoWorkflowCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .namespaceId("x")
                .goal("x")
                .agentPrivileges(List.of(1))
                .preApprovedAgentPrivileges(List.of(1))
                .workflowDefinition("x")
                .allowAgentToRequestUser(true)
                .environment(GitLabWorkflowEnvironment.CHAT_PARTIAL)
                .aiCatalogItemVersionId("x")
                .issueId(BigInteger.ONE)
                .mergeRequestId(BigInteger.ONE)
                .webSearchEnabled(true)
                .source(GitLabDuoWorkflowSourceType.SLACK)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("namespaceId", "x"),
                        entry("goal", "x"),
                        entry("agentPrivileges", List.of(1)),
                        entry("preApprovedAgentPrivileges", List.of(1)),
                        entry("workflowDefinition", "x"),
                        entry("allowAgentToRequestUser", true),
                        entry("environment", "CHAT_PARTIAL"),
                        entry("aiCatalogItemVersionId", "x"),
                        entry("issueId", "1"),
                        entry("mergeRequestId", "1"),
                        entry("webSearchEnabled", true),
                        entry("source", "SLACK"));
    }
}
