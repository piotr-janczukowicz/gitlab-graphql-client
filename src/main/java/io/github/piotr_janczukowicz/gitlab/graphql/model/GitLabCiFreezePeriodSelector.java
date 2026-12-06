package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabCiFreezePeriodSelector {

    @Nullable String cronTimezone();

    String endCron();

    @Nullable Instant endTime();

    String startCron();

    @Nullable Instant startTime();

    GitLabCiFreezePeriodStatus status();
}
