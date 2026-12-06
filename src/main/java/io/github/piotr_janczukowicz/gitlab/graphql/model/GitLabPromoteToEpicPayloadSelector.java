package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabPromoteToEpicPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R epic(Function<GitLabEpicSelector, R> selection);

    List<String> errors();

    <R extends @Nullable Object> @Nullable R issue(Function<GitLabIssueSelector, R> selection);
}
