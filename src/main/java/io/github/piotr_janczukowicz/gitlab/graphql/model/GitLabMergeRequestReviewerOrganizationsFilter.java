package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabMergeRequestReviewerOrganizationsFilter(
        @Nullable String search,
        @Experimental @Nullable Boolean excludeDefault,
        @Experimental @Nullable GitLabOrganizationState state,
        @Nullable Boolean soloOwned) {}
