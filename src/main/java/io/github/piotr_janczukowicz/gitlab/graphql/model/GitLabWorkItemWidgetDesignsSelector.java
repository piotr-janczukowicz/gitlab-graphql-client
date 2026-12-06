package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetDesignsSelector {

    <R extends @Nullable Object> @Nullable R designCollection(Function<GitLabDesignCollectionSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
