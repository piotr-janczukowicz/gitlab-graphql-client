package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabLinkedWorkItemTypeSelector {

    Instant linkCreatedAt();

    String linkId();

    String linkType();

    Instant linkUpdatedAt();

    <R extends @Nullable Object> @Nullable R workItem(Function<GitLabWorkItemSelector, R> selection);

    GitLabWorkItemState workItemState();
}
