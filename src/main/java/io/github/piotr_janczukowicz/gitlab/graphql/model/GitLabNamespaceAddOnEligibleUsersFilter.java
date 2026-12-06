package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabNamespaceAddOnEligibleUsersFilter(
        @Nullable GitLabSubscriptionsUserSort sort,
        @Nullable String search,
        @Nullable String filterByAssignedSeat) {}
