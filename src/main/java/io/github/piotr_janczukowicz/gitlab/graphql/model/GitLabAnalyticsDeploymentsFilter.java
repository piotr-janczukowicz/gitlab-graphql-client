package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAnalyticsDeploymentsFilter(
        @Nullable GitLabAggregationScopeInput descendantsScope,
        @Nullable List<String> status,
        @Nullable List<String> statusNot,
        @Nullable List<String> environmentId,
        @Nullable List<String> environmentIdNot,
        @Nullable List<String> ref,
        @Nullable List<String> refNot,
        @Nullable List<String> userId,
        @Nullable List<String> userIdNot,
        @Nullable Instant createdAtFrom,
        @Nullable Instant createdAtTo,
        @Nullable Instant finishedAtFrom,
        @Nullable Instant finishedAtTo) {
    public GitLabAnalyticsDeploymentsFilter {
        status = ListUtils.copy(status);
        statusNot = ListUtils.copy(statusNot);
        environmentId = ListUtils.copy(environmentId);
        environmentIdNot = ListUtils.copy(environmentIdNot);
        ref = ListUtils.copy(ref);
        refNot = ListUtils.copy(refNot);
        userId = ListUtils.copy(userId);
        userIdNot = ListUtils.copy(userIdNot);
    }
}
