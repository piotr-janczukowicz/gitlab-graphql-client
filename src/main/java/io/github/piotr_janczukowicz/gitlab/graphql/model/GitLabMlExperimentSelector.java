package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMlExperimentSelector {

    int candidateCount();

    <R extends @Nullable Object> Connection<R> candidates(
            Paging paging, Function<GitLabMlCandidateSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitLabUserCoreSelector, R> selection);

    String id();

    @Nullable String modelId();

    String name();

    String path();

    Instant updatedAt();
}
