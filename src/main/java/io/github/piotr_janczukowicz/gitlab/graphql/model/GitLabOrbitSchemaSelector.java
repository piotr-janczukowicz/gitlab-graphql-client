package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitSchemaSelector {

    <R extends @Nullable Object> Connection<R> edges(
            Paging paging, Function<GitLabOrbitSchemaEdgeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> nodes(
            Paging paging, Function<GitLabOrbitSchemaNodeSelector, R> selection);
}
