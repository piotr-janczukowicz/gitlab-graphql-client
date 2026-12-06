package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDiscussionToggleResolvePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R discussion(Function<GitLabDiscussionSelector, R> selection);

    List<String> errors();
}
