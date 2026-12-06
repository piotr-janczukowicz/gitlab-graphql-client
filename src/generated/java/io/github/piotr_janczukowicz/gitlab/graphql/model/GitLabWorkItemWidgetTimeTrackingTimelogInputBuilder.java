package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder {

    private String timeSpent;
    private Instant spentAt;
    private String summary;

    private GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder() {}

    public static GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder builder() {
        return new GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder();
    }

    public static GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder builder(final GitLabWorkItemWidgetTimeTrackingTimelogInput from) {
        return new GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder()
                .timeSpent(from.timeSpent())
                .spentAt(from.spentAt())
                .summary(from.summary());
    }

    public GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder timeSpent(final String timeSpent) {
        this.timeSpent = timeSpent;
        return this;
    }

    public GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder spentAt(final Instant spentAt) {
        this.spentAt = spentAt;
        return this;
    }

    public GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitLabWorkItemWidgetTimeTrackingTimelogInput build() {
        return new GitLabWorkItemWidgetTimeTrackingTimelogInput(timeSpent, spentAt, summary);
    }
}
