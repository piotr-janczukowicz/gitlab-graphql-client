package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetWeightInputBuilder {

    private Integer weight;

    private GitLabWorkItemWidgetWeightInputBuilder() {}

    public static GitLabWorkItemWidgetWeightInputBuilder builder() {
        return new GitLabWorkItemWidgetWeightInputBuilder();
    }

    public static GitLabWorkItemWidgetWeightInputBuilder builder(final GitLabWorkItemWidgetWeightInput from) {
        return new GitLabWorkItemWidgetWeightInputBuilder()
                .weight(from.weight());
    }

    public GitLabWorkItemWidgetWeightInputBuilder weight(final Integer weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemWidgetWeightInput build() {
        return new GitLabWorkItemWidgetWeightInput(weight);
    }
}
