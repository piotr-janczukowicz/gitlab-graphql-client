package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabRunnerPlatformSelector {

    <R extends @Nullable Object> Connection<R> architectures(
            Paging paging, Function<GitLabRunnerArchitectureSelector, R> selection);

    String humanReadableName();

    String name();
}
