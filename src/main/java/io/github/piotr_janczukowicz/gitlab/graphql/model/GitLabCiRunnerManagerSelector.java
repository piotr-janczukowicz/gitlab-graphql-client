package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiRunnerManagerSelector {

    @Nullable String architectureName();

    @Nullable Instant contactedAt();

    @Nullable Instant createdAt();

    @Nullable String executorName();

    String id();

    @Nullable String ipAddress();

    @Nullable GitLabCiRunnerJobExecutionStatus jobExecutionStatus();

    @Nullable String platformName();

    @Nullable String revision();

    <R extends @Nullable Object> @Nullable R runner(Function<GitLabCiRunnerSelector, R> selection);

    GitLabCiRunnerStatus status();

    String systemId();

    @Nullable GitLabCiRunnerUpgradeStatus upgradeStatus();

    @Nullable String version();
}
