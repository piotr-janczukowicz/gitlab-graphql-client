package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDuoWorkflowMergeRequestLinkSelector {

    Instant createdAt();

    GitLabDuoWorkflowMergeRequestLinkType linkType();

    <R extends @Nullable Object> @Nullable R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workflow(Function<GitLabDuoWorkflowSelector, R> selection);
}
