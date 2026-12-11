package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCommitCreatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    @Nullable String commitPipelinePath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.7")
    List<String> content();

    List<String> errors();
}
