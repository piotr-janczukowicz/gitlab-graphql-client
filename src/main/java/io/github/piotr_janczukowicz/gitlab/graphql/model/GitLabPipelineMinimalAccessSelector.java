package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPipelineMinimalAccessSelector {

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    String id();

    @Nullable String iid();

    @Nullable String path();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectInterfaceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
