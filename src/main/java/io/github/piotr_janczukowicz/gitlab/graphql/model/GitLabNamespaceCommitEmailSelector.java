package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabNamespaceCommitEmailSelector {

    Instant createdAt();

    <R extends @Nullable Object> R email(Function<GitLabEmailSelector, R> selection);

    String id();

    <R extends @Nullable Object> R namespace(Function<GitLabNamespaceSelector, R> selection);

    Instant updatedAt();
}
