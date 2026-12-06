package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabJobArtifactsDestroyPayloadSelector {

    @Nullable String clientMutationId();

    int destroyedArtifactsCount();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R job(Function<GitLabCiJobSelector, R> selection);
}
