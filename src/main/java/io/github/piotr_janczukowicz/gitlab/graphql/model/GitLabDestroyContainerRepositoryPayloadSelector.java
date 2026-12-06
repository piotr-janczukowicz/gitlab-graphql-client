package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDestroyContainerRepositoryPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> R containerRepository(Function<GitLabContainerRepositorySelector, R> selection);

    List<String> errors();
}
