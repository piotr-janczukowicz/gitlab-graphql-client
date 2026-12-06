package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabEpicAddIssuePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R epic(Function<GitLabEpicSelector, R> selection);

    <R extends @Nullable Object> @Nullable R epicIssue(Function<GitLabEpicIssueSelector, R> selection);

    List<String> errors();
}
