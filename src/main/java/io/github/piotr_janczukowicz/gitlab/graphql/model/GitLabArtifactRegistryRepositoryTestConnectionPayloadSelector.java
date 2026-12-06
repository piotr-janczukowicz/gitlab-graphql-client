package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabArtifactRegistryRepositoryTestConnectionPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    @Nullable Integer httpStatus();

    @Nullable Instant lastHealthCheckedAt();

    @Nullable GitLabArtifactRegistryHealthStatus lastHealthStatus();

    @Nullable Boolean passed();
}
