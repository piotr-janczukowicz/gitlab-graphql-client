package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetHealthStatusInputBuilder {

    private GitLabHealthStatus healthStatus;

    private GitLabWorkItemWidgetHealthStatusInputBuilder() {}

    public static GitLabWorkItemWidgetHealthStatusInputBuilder builder() {
        return new GitLabWorkItemWidgetHealthStatusInputBuilder();
    }

    public static GitLabWorkItemWidgetHealthStatusInputBuilder builder(final GitLabWorkItemWidgetHealthStatusInput from) {
        return new GitLabWorkItemWidgetHealthStatusInputBuilder()
                .healthStatus(from.healthStatus());
    }

    public GitLabWorkItemWidgetHealthStatusInputBuilder healthStatus(final GitLabHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabWorkItemWidgetHealthStatusInput build() {
        return new GitLabWorkItemWidgetHealthStatusInput(healthStatus);
    }
}
