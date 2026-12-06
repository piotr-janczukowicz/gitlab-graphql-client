package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabClusterAgentTokenCreatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    @Nullable String secret();

    <R extends @Nullable Object> @Nullable R token(Function<GitLabClusterAgentTokenSelector, R> selection);
}
