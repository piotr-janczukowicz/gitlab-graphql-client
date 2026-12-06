package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSentryErrorSelector {

    int count();

    String culprit();

    String externalUrl();

    Instant firstSeen();

    <R extends @Nullable Object> List<R> frequency(Function<GitLabSentryErrorFrequencySelector, R> selection);

    String id();

    Instant lastSeen();

    @Nullable String message();

    String sentryId();

    String sentryProjectId();

    String sentryProjectName();

    String sentryProjectSlug();

    String shortId();

    GitLabSentryErrorStatus status();

    String title();

    String type();

    int userCount();
}
