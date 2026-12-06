package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCreateBranchPayloadSelector {

    <R extends @Nullable Object> @Nullable R branch(Function<GitLabBranchSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
