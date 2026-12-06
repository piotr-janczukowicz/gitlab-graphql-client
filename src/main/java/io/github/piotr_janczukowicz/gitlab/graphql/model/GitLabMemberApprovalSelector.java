package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMemberApprovalSelector {

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R member(Function<GitLabMemberInterfaceSelector, R> selection);

    @Nullable String memberRoleId();

    <R extends @Nullable Object> @Nullable R newAccessLevel(Function<GitLabAccessLevelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R oldAccessLevel(Function<GitLabAccessLevelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requestedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reviewedBy(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String status();

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
