package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSentryDetailedErrorSelector {

    int count();

    String culprit();

    String externalBaseUrl();

    String externalUrl();

    @Nullable String firstReleaseLastCommit();

    @Nullable String firstReleaseShortVersion();

    @Nullable String firstReleaseVersion();

    Instant firstSeen();

    <R extends @Nullable Object> List<R> frequency(Function<GitLabSentryErrorFrequencySelector, R> selection);

    @Nullable String gitlabCommit();

    @Nullable String gitlabCommitPath();

    @Nullable String gitlabIssuePath();

    String id();

    @Nullable Boolean integrated();

    @Nullable String lastReleaseLastCommit();

    @Nullable String lastReleaseShortVersion();

    @Nullable String lastReleaseVersion();

    Instant lastSeen();

    @Nullable String message();

    String sentryId();

    String sentryProjectId();

    String sentryProjectName();

    String sentryProjectSlug();

    String shortId();

    GitLabSentryErrorStatus status();

    <R extends @Nullable Object> R tags(Function<GitLabSentryErrorTagsSelector, R> selection);

    String title();

    String type();

    int userCount();
}
