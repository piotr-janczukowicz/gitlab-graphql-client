package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupSecretSelector {

    @Nullable Instant createdAt();

    @Nullable String description();

    @Nullable String environment();

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    @Nullable Integer metadataVersion();

    String name();

    boolean isProtected();

    <R extends @Nullable Object> @Nullable R rotationInfo(Function<GitLabSecretRotationInfoSelector, R> selection);

    GitLabSecretStatus status();
}
