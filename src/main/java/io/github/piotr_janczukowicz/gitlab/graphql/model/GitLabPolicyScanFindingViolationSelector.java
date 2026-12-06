package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPolicyScanFindingViolationSelector {

    @Nullable GitLabJson location();

    @Nullable String name();

    @Nullable String path();

    GitLabVulnerabilityReportType reportType();

    @Nullable GitLabVulnerabilitySeverity severity();
}
