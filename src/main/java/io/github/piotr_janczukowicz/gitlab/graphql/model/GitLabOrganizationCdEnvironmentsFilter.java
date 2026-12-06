package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationCdEnvironmentsFilter(
        @Nullable GitLabCdEnvironmentTier tier,
        @Nullable String search,
        @Nullable String applicationId,
        @Nullable GitLabCdEnvironmentStatus status) {}
