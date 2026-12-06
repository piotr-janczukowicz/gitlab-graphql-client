package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignManagementMovePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R designCollection(Function<GitLabDesignCollectionSelector, R> selection);

    List<String> errors();
}
