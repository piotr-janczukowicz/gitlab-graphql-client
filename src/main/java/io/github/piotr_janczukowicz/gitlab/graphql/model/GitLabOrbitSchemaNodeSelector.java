package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitSchemaNodeSelector {

    @Nullable String description();

    <R extends @Nullable Object> @Nullable R display(Function<GitLabOrbitSchemaDisplaySelector, R> selection);

    <R extends @Nullable Object> R domain(Function<GitLabOrbitSchemaDomainSelector, R> selection);

    @Nullable String labelProperty();

    String name();

    @Nullable String primaryKey();

    <R extends @Nullable Object> Connection<R> properties(
            Paging paging, Function<GitLabOrbitSchemaPropertySelector, R> selection);
}
