package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAiActionInputBuilder {

    private String clientMutationId;
    private GitLabAiExplainVulnerabilityInput explainVulnerability;
    private GitLabAiResolveVulnerabilityInput resolveVulnerability;
    private GitLabAiSummarizeReviewInput summarizeReview;
    private GitLabAiGenerateDescriptionInput generateDescription;
    private GitLabAiGenerateCommitMessageInput generateCommitMessage;
    private GitLabAiChatInput chat;
    private GitLabAiSummarizeNewMergeRequestInput summarizeNewMergeRequest;
    private GitLabAiAgenticChatInput agenticChat;
    private String clientSubscriptionId;
    private String platformOrigin;
    private String projectId;
    private String rootNamespaceId;
    private GitLabAiConversationsThreadsConversationType conversationType;
    private String threadId;

    private GitLabAiActionInputBuilder() {}

    public static GitLabAiActionInputBuilder builder() {
        return new GitLabAiActionInputBuilder();
    }

    public static GitLabAiActionInputBuilder builder(final GitLabAiActionInput from) {
        return new GitLabAiActionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .explainVulnerability(from.explainVulnerability())
                .resolveVulnerability(from.resolveVulnerability())
                .summarizeReview(from.summarizeReview())
                .generateDescription(from.generateDescription())
                .generateCommitMessage(from.generateCommitMessage())
                .chat(from.chat())
                .summarizeNewMergeRequest(from.summarizeNewMergeRequest())
                .agenticChat(from.agenticChat())
                .clientSubscriptionId(from.clientSubscriptionId())
                .platformOrigin(from.platformOrigin())
                .projectId(from.projectId())
                .rootNamespaceId(from.rootNamespaceId())
                .conversationType(from.conversationType())
                .threadId(from.threadId());
    }

    public GitLabAiActionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabAiActionInputBuilder explainVulnerability(final GitLabAiExplainVulnerabilityInput explainVulnerability) {
        this.explainVulnerability = explainVulnerability;
        return this;
    }

    public GitLabAiActionInputBuilder resolveVulnerability(final GitLabAiResolveVulnerabilityInput resolveVulnerability) {
        this.resolveVulnerability = resolveVulnerability;
        return this;
    }

    public GitLabAiActionInputBuilder summarizeReview(final GitLabAiSummarizeReviewInput summarizeReview) {
        this.summarizeReview = summarizeReview;
        return this;
    }

    public GitLabAiActionInputBuilder generateDescription(final GitLabAiGenerateDescriptionInput generateDescription) {
        this.generateDescription = generateDescription;
        return this;
    }

    public GitLabAiActionInputBuilder generateCommitMessage(final GitLabAiGenerateCommitMessageInput generateCommitMessage) {
        this.generateCommitMessage = generateCommitMessage;
        return this;
    }

    public GitLabAiActionInputBuilder chat(final GitLabAiChatInput chat) {
        this.chat = chat;
        return this;
    }

    public GitLabAiActionInputBuilder summarizeNewMergeRequest(final GitLabAiSummarizeNewMergeRequestInput summarizeNewMergeRequest) {
        this.summarizeNewMergeRequest = summarizeNewMergeRequest;
        return this;
    }

    public GitLabAiActionInputBuilder agenticChat(final GitLabAiAgenticChatInput agenticChat) {
        this.agenticChat = agenticChat;
        return this;
    }

    public GitLabAiActionInputBuilder clientSubscriptionId(final String clientSubscriptionId) {
        this.clientSubscriptionId = clientSubscriptionId;
        return this;
    }

    public GitLabAiActionInputBuilder platformOrigin(final String platformOrigin) {
        this.platformOrigin = platformOrigin;
        return this;
    }

    public GitLabAiActionInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabAiActionInputBuilder rootNamespaceId(final String rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabAiActionInputBuilder conversationType(final GitLabAiConversationsThreadsConversationType conversationType) {
        this.conversationType = conversationType;
        return this;
    }

    public GitLabAiActionInputBuilder threadId(final String threadId) {
        this.threadId = threadId;
        return this;
    }

    public GitLabAiActionInput build() {
        return new GitLabAiActionInput(clientMutationId, explainVulnerability, resolveVulnerability, summarizeReview, generateDescription, generateCommitMessage, chat, summarizeNewMergeRequest, agenticChat, clientSubscriptionId, platformOrigin, projectId, rootNamespaceId, conversationType, threadId);
    }
}
