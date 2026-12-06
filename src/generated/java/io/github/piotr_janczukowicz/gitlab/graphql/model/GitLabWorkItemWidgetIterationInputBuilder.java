package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetIterationInputBuilder {

    private String iterationId;

    private GitLabWorkItemWidgetIterationInputBuilder() {}

    public static GitLabWorkItemWidgetIterationInputBuilder builder() {
        return new GitLabWorkItemWidgetIterationInputBuilder();
    }

    public static GitLabWorkItemWidgetIterationInputBuilder builder(final GitLabWorkItemWidgetIterationInput from) {
        return new GitLabWorkItemWidgetIterationInputBuilder()
                .iterationId(from.iterationId());
    }

    public GitLabWorkItemWidgetIterationInputBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabWorkItemWidgetIterationInput build() {
        return new GitLabWorkItemWidgetIterationInput(iterationId);
    }
}
