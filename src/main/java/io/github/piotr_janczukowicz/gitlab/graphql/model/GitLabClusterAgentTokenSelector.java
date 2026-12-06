package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabClusterAgentTokenSelector {

    <R extends @Nullable Object> @Nullable R clusterAgent(Function<GitLabClusterAgentSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdByUser(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String description();

    String id();

    @Nullable Instant lastUsedAt();

    @Nullable String name();

    @Nullable GitLabAgentTokenStatus status();
}
