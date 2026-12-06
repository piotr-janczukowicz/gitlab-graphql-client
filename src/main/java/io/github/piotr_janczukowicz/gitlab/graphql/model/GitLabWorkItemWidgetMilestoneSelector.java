package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetMilestoneSelector {

    <R extends @Nullable Object> @Nullable R milestone(Function<GitLabMilestoneSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
