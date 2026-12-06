package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabRepositionImageDiffNotePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R note(Function<GitLabNoteSelector, R> selection);

    <R extends @Nullable Object> @Nullable R quickActionsStatus(
            Function<GitLabQuickActionsStatusSelector, R> selection);
}
