package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDuoWorkflowNoteLinkSelector {

    Instant createdAt();

    GitLabDuoWorkflowNoteLinkType linkType();

    <R extends @Nullable Object> @Nullable R note(Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> @Nullable R workflow(Function<GitLabDuoWorkflowSelector, R> selection);
}
