package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEventSelector {

    GitLabEventAction action();

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pushEventPayload(Function<GitLabPushEventPayloadSelector, R> selection);

    <R extends @Nullable Object> @Nullable R target(Function<GitLabEventTargetTypeSelector, R> selection);

    Instant updatedAt();
}
