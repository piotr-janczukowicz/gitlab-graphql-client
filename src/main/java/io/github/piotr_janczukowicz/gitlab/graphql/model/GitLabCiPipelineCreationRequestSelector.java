package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabCiPipelineCreationRequestSelector {

    @Nullable String error();

    @Nullable String id();

    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineSelector, R> selection);

    @Nullable String pipelineId();

    GitLabCiPipelineCreationStatus status();

    boolean userInitiated();
}
