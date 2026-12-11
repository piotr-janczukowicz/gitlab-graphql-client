package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactCentralRpmPackageDetailsVersionsFilter(
        @Experimental @Nullable GitLabArtifactCentralVersionSort sort,
        @Experimental @Nullable String architecture) {}
