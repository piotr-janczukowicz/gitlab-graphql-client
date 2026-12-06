package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCreateClusterAgentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R clusterAgent(Function<GitLabClusterAgentSelector, R> selection);

    List<String> errors();
}
