package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProjectSecretSelector {

    @Nullable String branch();

    @Nullable Instant createdAt();

    @Nullable String description();

    @Nullable String environment();

    @Nullable Integer metadataVersion();

    String name();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R rotationInfo(Function<GitLabSecretRotationInfoSelector, R> selection);

    GitLabSecretStatus status();
}
