package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabAnalyzerGroupStatusTypeSelector {

    GitLabAnalyzerTypeForStatus analyzerType();

    int failure();

    int namespaceId();

    int notConfigured();

    int stale();

    int success();

    int totalProjectsCount();

    Instant updatedAt();
}
