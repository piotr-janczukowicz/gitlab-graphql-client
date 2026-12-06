package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;

public interface GitLabBurnupChartDailyTotalsSelector {

    int completedCount();

    int completedWeight();

    LocalDate date();

    int scopeCount();

    int scopeWeight();
}
