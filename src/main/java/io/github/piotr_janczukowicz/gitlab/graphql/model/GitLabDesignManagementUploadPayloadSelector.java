package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDesignManagementUploadPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> List<R> designs(Function<GitLabDesignSelector, R> selection);

    List<String> errors();

    <R extends @Nullable Object> List<R> skippedDesigns(Function<GitLabDesignSelector, R> selection);
}
