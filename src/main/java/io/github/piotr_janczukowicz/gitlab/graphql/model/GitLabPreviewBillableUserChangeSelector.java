package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPreviewBillableUserChangeSelector {

    @Nullable Integer newBillableUserCount();

    @Nullable Integer seatsInSubscription();

    @Nullable Boolean willIncreaseOverage();
}
