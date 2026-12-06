package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabFindingDueDatesSetPayloadSelector {

    @Nullable Integer assigned();

    <R extends @Nullable Object> List<R> errors(Function<GitLabFindingDueDatesSetErrorSelector, R> selection);

    @Nullable Integer removed();

    @Nullable Integer skipped();
}
