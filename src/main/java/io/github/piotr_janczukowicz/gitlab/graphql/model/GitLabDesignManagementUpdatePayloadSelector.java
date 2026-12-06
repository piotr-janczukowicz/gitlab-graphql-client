package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignManagementUpdatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> R design(Function<GitLabDesignSelector, R> selection);

    List<String> errors();
}
