package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCodeQualityReportSummarySelector {

    @Nullable Integer blocker();

    @Nullable Integer count();

    @Nullable Integer critical();

    @Nullable Integer info();

    @Nullable Integer major();

    @Nullable Integer minor();

    @Nullable Integer unknown();
}
