package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiMinutesNamespaceMonthlyUsageSelector {

    @Nullable Integer minutes();

    @Nullable String month();

    @Nullable LocalDate monthIso8601();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.1")
    <R extends @Nullable Object> Connection<R> projects(
            Paging paging, Function<GitLabCiMinutesProjectMonthlyUsageSelector, R> selection);

    @Nullable Integer sharedRunnersDuration();
}
