package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDuoWorkflowWorkflowLinkSelector {

    Instant createdAt();

    GitLabDuoWorkflowWorkflowLinkType linkType();

    <R extends @Nullable Object> @Nullable R linkedWorkflow(Function<GitLabDuoWorkflowSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workflow(Function<GitLabDuoWorkflowSelector, R> selection);
}
