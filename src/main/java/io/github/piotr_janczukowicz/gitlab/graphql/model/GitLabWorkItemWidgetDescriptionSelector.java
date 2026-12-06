package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetDescriptionSelector {

    @Nullable String description();

    @Nullable String descriptionHtml();

    boolean edited();

    @Nullable Instant lastEditedAt();

    <R extends @Nullable Object> @Nullable R lastEditedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R taskCompletionStatus(Function<GitLabTaskCompletionStatusSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
