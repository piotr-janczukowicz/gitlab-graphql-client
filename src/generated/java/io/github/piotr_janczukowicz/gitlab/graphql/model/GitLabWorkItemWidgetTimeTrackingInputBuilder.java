package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetTimeTrackingInputBuilder {

    private String timeEstimate;
    private GitLabWorkItemWidgetTimeTrackingTimelogInput timelog;

    private GitLabWorkItemWidgetTimeTrackingInputBuilder() {}

    public static GitLabWorkItemWidgetTimeTrackingInputBuilder builder() {
        return new GitLabWorkItemWidgetTimeTrackingInputBuilder();
    }

    public static GitLabWorkItemWidgetTimeTrackingInputBuilder builder(final GitLabWorkItemWidgetTimeTrackingInput from) {
        return new GitLabWorkItemWidgetTimeTrackingInputBuilder()
                .timeEstimate(from.timeEstimate())
                .timelog(from.timelog());
    }

    public GitLabWorkItemWidgetTimeTrackingInputBuilder timeEstimate(final String timeEstimate) {
        this.timeEstimate = timeEstimate;
        return this;
    }

    public GitLabWorkItemWidgetTimeTrackingInputBuilder timelog(final GitLabWorkItemWidgetTimeTrackingTimelogInput timelog) {
        this.timelog = timelog;
        return this;
    }

    public GitLabWorkItemWidgetTimeTrackingInput build() {
        return new GitLabWorkItemWidgetTimeTrackingInput(timeEstimate, timelog);
    }
}
