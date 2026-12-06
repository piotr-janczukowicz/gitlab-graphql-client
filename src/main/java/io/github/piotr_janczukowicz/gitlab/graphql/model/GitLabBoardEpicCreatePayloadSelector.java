package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitLabBoardEpicCreatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R epic(Function<GitLabEpicSelector, R> selection);

    List<String> errors();
}
