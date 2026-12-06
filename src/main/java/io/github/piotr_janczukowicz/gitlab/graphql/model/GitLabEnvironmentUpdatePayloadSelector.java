package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEnvironmentUpdatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R environment(Function<GitLabEnvironmentSelector, R> selection);

    List<String> errors();
}
