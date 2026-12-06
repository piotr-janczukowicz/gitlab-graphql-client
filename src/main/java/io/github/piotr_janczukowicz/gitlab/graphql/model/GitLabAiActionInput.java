package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiActionInput(
        @Nullable String clientMutationId,
        @Nullable GitLabAiExplainVulnerabilityInput explainVulnerability,
        @Nullable GitLabAiResolveVulnerabilityInput resolveVulnerability,
        @Nullable GitLabAiSummarizeReviewInput summarizeReview,
        @Nullable GitLabAiGenerateDescriptionInput generateDescription,
        @Nullable GitLabAiGenerateCommitMessageInput generateCommitMessage,
        @Nullable GitLabAiChatInput chat,
        @Nullable GitLabAiSummarizeNewMergeRequestInput summarizeNewMergeRequest,
        @Nullable GitLabAiAgenticChatInput agenticChat,
        @Nullable String clientSubscriptionId,
        @Nullable String platformOrigin,
        @Nullable String projectId,
        @Nullable String rootNamespaceId,
        @Nullable GitLabAiConversationsThreadsConversationType conversationType,
        @Nullable String threadId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("explainVulnerability", explainVulnerability, GitLabAiExplainVulnerabilityInput::toVariable)
                .value("resolveVulnerability", resolveVulnerability, GitLabAiResolveVulnerabilityInput::toVariable)
                .value("summarizeReview", summarizeReview, GitLabAiSummarizeReviewInput::toVariable)
                .value("generateDescription", generateDescription, GitLabAiGenerateDescriptionInput::toVariable)
                .value("generateCommitMessage", generateCommitMessage, GitLabAiGenerateCommitMessageInput::toVariable)
                .value("chat", chat, GitLabAiChatInput::toVariable)
                .value(
                        "summarizeNewMergeRequest",
                        summarizeNewMergeRequest,
                        GitLabAiSummarizeNewMergeRequestInput::toVariable)
                .value("agenticChat", agenticChat, GitLabAiAgenticChatInput::toVariable)
                .value("clientSubscriptionId", clientSubscriptionId)
                .value("platformOrigin", platformOrigin)
                .value("projectId", projectId)
                .value("rootNamespaceId", rootNamespaceId)
                .value("conversationType", conversationType, GitLabAiConversationsThreadsConversationType::value)
                .value("threadId", threadId)
                .build();
    }
}
