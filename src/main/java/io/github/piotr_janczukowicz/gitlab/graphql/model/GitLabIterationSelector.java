package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabIterationSelector {

    Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    @Nullable Instant dueDate();

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    String id();

    String iid();

    <R extends @Nullable Object> R iterationCadence(Function<GitLabIterationCadenceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R report(
            GitLabIterationReportFilter filter, Function<GitLabTimeboxReportSelector, R> selection);

    <R extends @Nullable Object> @Nullable R report(Function<GitLabTimeboxReportSelector, R> selection);

    @Nullable String scopedPath();

    @Nullable String scopedUrl();

    int sequence();

    @Nullable Instant startDate();

    GitLabIterationState state();

    @Nullable String title();

    Instant updatedAt();

    String webPath();

    String webUrl();
}
