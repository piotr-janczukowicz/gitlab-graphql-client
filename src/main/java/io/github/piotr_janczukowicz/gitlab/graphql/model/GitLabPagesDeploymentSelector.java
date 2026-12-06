package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPagesDeploymentSelector {

    boolean active();

    @Nullable String ciBuildId();

    Instant createdAt();

    @Nullable Instant deletedAt();

    @Nullable Instant expiresAt();

    @Nullable Integer fileCount();

    String id();

    @Nullable String pathPrefix();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    @Nullable String rootDirectory();

    @Nullable BigInteger size();

    Instant updatedAt();

    String url();
}
