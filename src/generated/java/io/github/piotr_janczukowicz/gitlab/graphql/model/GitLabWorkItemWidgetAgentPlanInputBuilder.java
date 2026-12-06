package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetAgentPlanInputBuilder {

    private String content;
    private Integer readinessScore;
    private String readinessScoreFeedback;

    private GitLabWorkItemWidgetAgentPlanInputBuilder() {}

    public static GitLabWorkItemWidgetAgentPlanInputBuilder builder() {
        return new GitLabWorkItemWidgetAgentPlanInputBuilder();
    }

    public static GitLabWorkItemWidgetAgentPlanInputBuilder builder(final GitLabWorkItemWidgetAgentPlanInput from) {
        return new GitLabWorkItemWidgetAgentPlanInputBuilder()
                .content(from.content())
                .readinessScore(from.readinessScore())
                .readinessScoreFeedback(from.readinessScoreFeedback());
    }

    public GitLabWorkItemWidgetAgentPlanInputBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabWorkItemWidgetAgentPlanInputBuilder readinessScore(final Integer readinessScore) {
        this.readinessScore = readinessScore;
        return this;
    }

    public GitLabWorkItemWidgetAgentPlanInputBuilder readinessScoreFeedback(final String readinessScoreFeedback) {
        this.readinessScoreFeedback = readinessScoreFeedback;
        return this;
    }

    public GitLabWorkItemWidgetAgentPlanInput build() {
        return new GitLabWorkItemWidgetAgentPlanInput(content, readinessScore, readinessScoreFeedback);
    }
}
