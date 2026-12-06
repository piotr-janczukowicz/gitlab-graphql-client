package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSecurityAiFlowFeedbackCreateInputBuilder {

    private String clientMutationId;
    private String vulnerabilityId;
    private GitLabSecurityAiFlowFeedbackSentiment sentiment;
    private List<GitLabSecurityAiFlowFeedbackReason> reasons;

    private GitLabSecurityAiFlowFeedbackCreateInputBuilder() {}

    public static GitLabSecurityAiFlowFeedbackCreateInputBuilder builder() {
        return new GitLabSecurityAiFlowFeedbackCreateInputBuilder();
    }

    public static GitLabSecurityAiFlowFeedbackCreateInputBuilder builder(final GitLabSecurityAiFlowFeedbackCreateInput from) {
        return new GitLabSecurityAiFlowFeedbackCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .vulnerabilityId(from.vulnerabilityId())
                .sentiment(from.sentiment())
                .reasons(from.reasons());
    }

    public GitLabSecurityAiFlowFeedbackCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityAiFlowFeedbackCreateInputBuilder vulnerabilityId(final String vulnerabilityId) {
        this.vulnerabilityId = vulnerabilityId;
        return this;
    }

    public GitLabSecurityAiFlowFeedbackCreateInputBuilder sentiment(final GitLabSecurityAiFlowFeedbackSentiment sentiment) {
        this.sentiment = sentiment;
        return this;
    }

    public GitLabSecurityAiFlowFeedbackCreateInputBuilder reasons(final List<GitLabSecurityAiFlowFeedbackReason> reasons) {
        this.reasons = reasons;
        return this;
    }

    public GitLabSecurityAiFlowFeedbackCreateInput build() {
        return new GitLabSecurityAiFlowFeedbackCreateInput(clientMutationId, vulnerabilityId, sentiment, reasons);
    }
}
