package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactRegistryMavenPackageDetailsVersionSelectionFilter(
        @Experimental @Nullable Instant createdAfter,
        @Experimental @Nullable Instant createdBefore,
        @Experimental @Nullable String search,
        @Experimental @Nullable GitLabArtifactRegistryVersionSort sort) {}
