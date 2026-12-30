package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactCentralImageManifestsFilter(
        @Experimental @Nullable GitLabArtifactCentralManifestSort sort,
        @Experimental @Nullable Boolean includeReferrers,
        @Experimental @Nullable Boolean includeChildren,
        @Experimental @Nullable Instant createdAfter,
        @Experimental @Nullable Instant createdBefore) {}
