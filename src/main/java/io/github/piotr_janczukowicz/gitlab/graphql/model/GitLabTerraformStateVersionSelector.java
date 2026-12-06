package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTerraformStateVersionSelector {

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R createdByUser(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String downloadPath();

    String id();

    <R extends @Nullable Object> @Nullable R job(Function<GitLabCiJobSelector, R> selection);

    @Nullable Integer serial();

    Instant updatedAt();
}
