package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCodeQualityDegradationSelector {

    String description();

    String engineName();

    String fingerprint();

    int line();

    String path();

    GitLabCodeQualityDegradationSeverity severity();

    @Nullable String webUrl();
}
