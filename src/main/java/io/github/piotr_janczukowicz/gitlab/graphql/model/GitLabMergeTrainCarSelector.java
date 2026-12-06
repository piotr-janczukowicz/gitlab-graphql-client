package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMergeTrainCarSelector {

    Instant createdAt();

    @Nullable Integer duration();

    String id();

    @Nullable Integer index();

    <R extends @Nullable Object> R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    @Nullable Instant mergedAt();

    <R extends @Nullable Object> @Nullable R pipeline(Function<GitLabPipelineSelector, R> selection);

    GitLabCarStatus status();

    String targetBranch();

    <R extends @Nullable Object> R targetProject(Function<GitLabProjectSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R userPermissions(Function<GitLabCarPermissionsSelector, R> selection);
}
