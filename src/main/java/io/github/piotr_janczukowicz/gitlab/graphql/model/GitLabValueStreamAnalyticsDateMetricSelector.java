package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabValueStreamAnalyticsDateMetricSelector {

    @Nullable LocalDate date();

    String identifier();

    <R extends @Nullable Object> List<R> links(Function<GitLabValueStreamMetricLinkTypeSelector, R> selection);

    String title();

    @Nullable String unit();

    @Nullable Double value();
}
