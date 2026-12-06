package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabValueStreamAnalyticsMetricSelector {

    String identifier();

    <R extends @Nullable Object> List<R> links(Function<GitLabValueStreamMetricLinkTypeSelector, R> selection);

    String title();

    @Nullable String unit();

    @Nullable Double value();
}
