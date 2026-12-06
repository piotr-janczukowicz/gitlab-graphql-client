package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdApplicationFlowDefinitionSelector {

    <R extends @Nullable Object> @Nullable R application(Function<GitLabCdApplicationSelector, R> selection);

    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String definition();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> definitionSteps(Function<GitLabCdDefinitionStepSelector, R> selection);

    String id();

    Instant updatedAt();

    int version();
}
