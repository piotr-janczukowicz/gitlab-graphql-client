package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMergeRequestCreateWorkItemRelationsPayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> List<R> workItemRelations(
            Function<GitLabMergeRequestWorkItemRelationSelector, R> selection);
}
