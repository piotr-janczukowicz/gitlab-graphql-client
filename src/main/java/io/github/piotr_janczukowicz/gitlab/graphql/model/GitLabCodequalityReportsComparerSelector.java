package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCodequalityReportsComparerSelector {

    <R extends @Nullable Object> @Nullable R report(
            Function<GitLabCodequalityReportsComparerReportSelector, R> selection);

    @Nullable GitLabCodequalityReportsComparerReportGenerationStatus status();
}
