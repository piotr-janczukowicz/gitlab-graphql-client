package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabCodeCoverageSummarySelector {

    @Nullable Double averageCoverage();

    @Nullable Integer coverageCount();

    @Nullable LocalDate lastUpdatedOn();
}
