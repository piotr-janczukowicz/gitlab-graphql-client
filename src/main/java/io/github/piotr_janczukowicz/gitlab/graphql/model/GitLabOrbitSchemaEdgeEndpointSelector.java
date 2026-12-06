package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitSchemaEdgeEndpointSelector {

    <R extends @Nullable Object> R source(Function<GitLabOrbitSchemaNodeSelector, R> selection);

    <R extends @Nullable Object> R target(Function<GitLabOrbitSchemaNodeSelector, R> selection);
}
