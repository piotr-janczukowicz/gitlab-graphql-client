package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabVulnerabilitiesOverTimeSelector {

    <R extends @Nullable Object> List<R> byReportType(
            Function<GitLabVulnerabilityReportTypeCountSelector, R> selection);

    <R extends @Nullable Object> List<R> bySeverity(Function<GitLabVulnerabilitySeverityCountSelector, R> selection);

    int count();

    LocalDate date();
}
