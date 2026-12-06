package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabClusterAgentActivityEventSelector {

    <R extends @Nullable Object> @Nullable R agentToken(Function<GitLabClusterAgentTokenSelector, R> selection);

    @Nullable String kind();

    @Nullable String level();

    @Nullable Instant recordedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
