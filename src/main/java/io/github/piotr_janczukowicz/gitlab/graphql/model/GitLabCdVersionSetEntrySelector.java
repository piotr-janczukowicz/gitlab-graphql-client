package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdVersionSetEntrySelector {

    <R extends @Nullable Object> @Nullable R artifactSource(Function<GitLabCdArtifactSourceSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R service(Function<GitLabCdServiceSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> @Nullable R version(Function<GitLabCdVersionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R versionSet(Function<GitLabCdVersionSetSelector, R> selection);
}
