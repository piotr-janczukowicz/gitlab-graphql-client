package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSubscriptionUsageUserEventsFilter(
        @Nullable List<String> flowTypes, @Nullable Boolean includeNonBillable) {
    public GitLabSubscriptionUsageUserEventsFilter {
        flowTypes = ListUtils.copy(flowTypes);
    }
}
