package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;

public interface GitLabSentryErrorFrequencySelector {

    int count();

    Instant time();
}
