package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetLabelsSelector {

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "16.7")
    @Nullable Boolean allowsScopedLabels();

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitLabLabelSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
