package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiActionInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiActionInput input = GitLabAiActionInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiActionInput input = GitLabAiActionInputBuilder.builder()
                .clientMutationId("x")
                .explainVulnerability(GitLabAiExplainVulnerabilityInputBuilder.builder()
                        .resourceId("x")
                        .build())
                .resolveVulnerability(GitLabAiResolveVulnerabilityInputBuilder.builder()
                        .resourceId("x")
                        .build())
                .summarizeReview(GitLabAiSummarizeReviewInputBuilder.builder()
                        .resourceId("x")
                        .build())
                .generateDescription(GitLabAiGenerateDescriptionInputBuilder.builder()
                        .resourceId("x")
                        .content("x")
                        .build())
                .generateCommitMessage(GitLabAiGenerateCommitMessageInputBuilder.builder()
                        .resourceId("x")
                        .build())
                .chat(GitLabAiChatInputBuilder.builder().content("x").build())
                .summarizeNewMergeRequest(GitLabAiSummarizeNewMergeRequestInputBuilder.builder()
                        .resourceId("x")
                        .sourceBranch("x")
                        .targetBranch("x")
                        .build())
                .agenticChat(GitLabAiAgenticChatInputBuilder.builder()
                        .resourceId("x")
                        .content("x")
                        .build())
                .clientSubscriptionId("x")
                .platformOrigin("x")
                .projectId("x")
                .rootNamespaceId("x")
                .conversationType(GitLabAiConversationsThreadsConversationType.DUO_CHAT_LEGACY)
                .threadId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("explainVulnerability", Map.ofEntries(entry("resourceId", "x"))),
                        entry("resolveVulnerability", Map.ofEntries(entry("resourceId", "x"))),
                        entry("summarizeReview", Map.ofEntries(entry("resourceId", "x"))),
                        entry("generateDescription", Map.ofEntries(entry("resourceId", "x"), entry("content", "x"))),
                        entry("generateCommitMessage", Map.ofEntries(entry("resourceId", "x"))),
                        entry("chat", Map.ofEntries(entry("content", "x"))),
                        entry(
                                "summarizeNewMergeRequest",
                                Map.ofEntries(
                                        entry("resourceId", "x"),
                                        entry("sourceBranch", "x"),
                                        entry("targetBranch", "x"))),
                        entry("agenticChat", Map.ofEntries(entry("resourceId", "x"), entry("content", "x"))),
                        entry("clientSubscriptionId", "x"),
                        entry("platformOrigin", "x"),
                        entry("projectId", "x"),
                        entry("rootNamespaceId", "x"),
                        entry("conversationType", "DUO_CHAT_LEGACY"),
                        entry("threadId", "x"));
    }
}
