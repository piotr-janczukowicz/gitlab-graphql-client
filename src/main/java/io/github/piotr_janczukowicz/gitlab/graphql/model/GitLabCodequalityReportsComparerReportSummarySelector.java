package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCodequalityReportsComparerReportSummarySelector {

    @Nullable Integer errored();

    @Nullable Integer resolved();

    @Nullable Integer total();
}
