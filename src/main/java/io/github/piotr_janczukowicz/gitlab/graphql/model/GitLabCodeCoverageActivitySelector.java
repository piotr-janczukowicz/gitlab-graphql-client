package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

public interface GitLabCodeCoverageActivitySelector {

    @Nullable Double averageCoverage();

    @Nullable Integer coverageCount();

    LocalDate date();

    @Nullable Integer projectCount();
}
