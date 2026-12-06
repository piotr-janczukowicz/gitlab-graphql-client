package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabArtifactDestroyPayloadSelector {

    <R extends @Nullable Object> @Nullable R artifact(Function<GitLabCiJobArtifactSelector, R> selection);

    @Nullable String clientMutationId();

    List<String> errors();
}
