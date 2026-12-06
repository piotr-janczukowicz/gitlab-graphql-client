package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCodequalityReportsComparerReportSelector {

    <R extends @Nullable Object> List<R> existingErrors(
            Function<GitLabCodequalityReportsComparerReportDegradationSelector, R> selection);

    <R extends @Nullable Object> List<R> newErrors(
            Function<GitLabCodequalityReportsComparerReportDegradationSelector, R> selection);

    <R extends @Nullable Object> List<R> resolvedErrors(
            Function<GitLabCodequalityReportsComparerReportDegradationSelector, R> selection);

    GitLabCodequalityReportsComparerStatus status();

    <R extends @Nullable Object> R summary(
            Function<GitLabCodequalityReportsComparerReportSummarySelector, R> selection);
}
