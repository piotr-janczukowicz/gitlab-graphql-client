package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabArtifactRegistryManifestsBulkDeletePayloadSelector {

    @Nullable String clientMutationId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer deletedCount();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R repository(
            Function<GitLabArtifactRegistryRepositorySelector, R> selection);
}
