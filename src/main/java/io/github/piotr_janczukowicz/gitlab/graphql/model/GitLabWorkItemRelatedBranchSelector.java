package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemRelatedBranchSelector {

    @Nullable String comparePath();

    String name();

    <R extends @Nullable Object> @Nullable R pipelineStatus(Function<GitLabDetailedStatusSelector, R> selection);
}
