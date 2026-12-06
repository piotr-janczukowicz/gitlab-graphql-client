package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitServiceStatusSelector {

    <R extends @Nullable Object> List<R> components(Function<GitLabOrbitServiceComponentSelector, R> selection);

    GitLabOrbitServiceState state();

    @Nullable String version();
}
