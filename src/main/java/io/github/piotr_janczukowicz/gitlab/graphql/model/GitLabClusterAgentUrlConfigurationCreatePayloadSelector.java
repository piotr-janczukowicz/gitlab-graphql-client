package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabClusterAgentUrlConfigurationCreatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R urlConfiguration(
            Function<GitLabClusterAgentUrlConfigurationSelector, R> selection);
}
