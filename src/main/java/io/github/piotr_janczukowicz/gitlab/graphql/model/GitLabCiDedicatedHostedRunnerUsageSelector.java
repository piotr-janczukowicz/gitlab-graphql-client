package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiDedicatedHostedRunnerUsageSelector {

    String billingMonth();

    LocalDate billingMonthIso8601();

    int computeMinutes();

    double computeMinutesUsage();

    double durationMinutes();

    int durationSeconds();

    <R extends @Nullable Object> @Nullable R rootNamespace(Function<GitLabNamespaceUnionSelector, R> selection);
}
