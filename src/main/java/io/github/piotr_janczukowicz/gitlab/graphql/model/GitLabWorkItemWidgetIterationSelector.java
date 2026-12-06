package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetIterationSelector {

    <R extends @Nullable Object> @Nullable R iteration(Function<GitLabIterationSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
