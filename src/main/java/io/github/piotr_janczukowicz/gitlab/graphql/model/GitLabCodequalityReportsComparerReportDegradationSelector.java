package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCodequalityReportsComparerReportDegradationSelector {

    String description();

    @Nullable String engineName();

    String filePath();

    String fingerprint();

    int line();

    GitLabCodeQualityDegradationSeverity severity();

    @Nullable String webUrl();
}
