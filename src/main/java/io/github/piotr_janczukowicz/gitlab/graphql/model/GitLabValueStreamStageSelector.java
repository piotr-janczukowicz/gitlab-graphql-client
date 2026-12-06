package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabValueStreamStageSelector {

    boolean custom();

    String endEventHtmlDescription();

    GitLabValueStreamStageEvent endEventIdentifier();

    <R extends @Nullable Object> @Nullable R endEventLabel(Function<GitLabLabelSelector, R> selection);

    boolean hidden();

    String id();

    <R extends @Nullable Object> R metrics(
            GitLabTimeframe timeframe,
            GitLabValueStreamStageMetricsFilter filter,
            Function<GitLabValueStreamStageMetricsSelector, R> selection);

    <R extends @Nullable Object> R metrics(
            GitLabTimeframe timeframe, Function<GitLabValueStreamStageMetricsSelector, R> selection);

    String name();

    String startEventHtmlDescription();

    GitLabValueStreamStageEvent startEventIdentifier();

    <R extends @Nullable Object> @Nullable R startEventLabel(Function<GitLabLabelSelector, R> selection);
}
