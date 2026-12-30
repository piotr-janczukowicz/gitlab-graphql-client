package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDapFactoryTriggersBuildSelector {

    <R extends @Nullable Object> List<R> failures(Function<GitLabDapFactoryTriggersBuildFailureSelector, R> selection);

    @Nullable Instant finishedAt();

    @Nullable String message();

    boolean retrying();

    GitLabDapFactoryTriggersBuildStatus status();

    @Nullable String version();
}
