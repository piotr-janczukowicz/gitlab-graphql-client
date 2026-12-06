package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabDestroyEpicBoardPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R epicBoard(Function<GitLabEpicBoardSelector, R> selection);

    List<String> errors();
}
