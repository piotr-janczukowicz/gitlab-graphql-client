package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabStandardsAdherenceChecksStatusSelector {

    int checksCompleted();

    Instant startedAt();

    int totalChecks();
}
