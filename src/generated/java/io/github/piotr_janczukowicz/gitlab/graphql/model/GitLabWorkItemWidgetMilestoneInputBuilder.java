package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetMilestoneInputBuilder {

    private String milestoneId;

    private GitLabWorkItemWidgetMilestoneInputBuilder() {}

    public static GitLabWorkItemWidgetMilestoneInputBuilder builder() {
        return new GitLabWorkItemWidgetMilestoneInputBuilder();
    }

    public static GitLabWorkItemWidgetMilestoneInputBuilder builder(final GitLabWorkItemWidgetMilestoneInput from) {
        return new GitLabWorkItemWidgetMilestoneInputBuilder()
                .milestoneId(from.milestoneId());
    }

    public GitLabWorkItemWidgetMilestoneInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabWorkItemWidgetMilestoneInput build() {
        return new GitLabWorkItemWidgetMilestoneInput(milestoneId);
    }
}
