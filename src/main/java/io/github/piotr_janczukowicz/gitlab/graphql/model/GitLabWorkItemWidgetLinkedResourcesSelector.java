package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetLinkedResourcesSelector {

    <R extends @Nullable Object> Connection<R> linkedResources(
            Paging paging, Function<GitLabWorkItemLinkedResourceSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
