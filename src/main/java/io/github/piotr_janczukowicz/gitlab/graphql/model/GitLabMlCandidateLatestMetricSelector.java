package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMlCandidateLatestMetricSelector {

    <R extends @Nullable Object> List<R> history(
            GitLabMlCandidateLatestMetricHistoryFilter filter, Function<GitLabMlCandidateMetricSelector, R> selection);

    <R extends @Nullable Object> List<R> history(Function<GitLabMlCandidateMetricSelector, R> selection);

    String id();

    @Nullable String name();

    int step();

    double value();
}
