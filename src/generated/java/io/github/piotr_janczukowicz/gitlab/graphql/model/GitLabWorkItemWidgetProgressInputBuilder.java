package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemWidgetProgressInputBuilder {

    private Integer currentValue;
    private Integer startValue;
    private Integer endValue;

    private GitLabWorkItemWidgetProgressInputBuilder() {}

    public static GitLabWorkItemWidgetProgressInputBuilder builder() {
        return new GitLabWorkItemWidgetProgressInputBuilder();
    }

    public static GitLabWorkItemWidgetProgressInputBuilder builder(final GitLabWorkItemWidgetProgressInput from) {
        return new GitLabWorkItemWidgetProgressInputBuilder()
                .currentValue(from.currentValue())
                .startValue(from.startValue())
                .endValue(from.endValue());
    }

    public GitLabWorkItemWidgetProgressInputBuilder currentValue(final Integer currentValue) {
        this.currentValue = currentValue;
        return this;
    }

    public GitLabWorkItemWidgetProgressInputBuilder startValue(final Integer startValue) {
        this.startValue = startValue;
        return this;
    }

    public GitLabWorkItemWidgetProgressInputBuilder endValue(final Integer endValue) {
        this.endValue = endValue;
        return this;
    }

    public GitLabWorkItemWidgetProgressInput build() {
        return new GitLabWorkItemWidgetProgressInput(currentValue, startValue, endValue);
    }
}
