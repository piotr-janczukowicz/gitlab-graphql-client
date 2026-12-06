package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabCreateAnnotationPayloadSelector {

    <R extends @Nullable Object> @Nullable R annotation(
            Function<GitLabMetricsDashboardAnnotationSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
