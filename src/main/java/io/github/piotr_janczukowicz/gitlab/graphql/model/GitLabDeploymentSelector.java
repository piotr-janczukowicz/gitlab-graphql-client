package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDeploymentSelector {

    <R extends @Nullable Object> @Nullable R approvalSummary(
            Function<GitLabDeploymentApprovalSummarySelector, R> selection);

    <R extends @Nullable Object> List<R> approvals(Function<GitLabDeploymentApprovalSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitLabCommitSelector, R> selection);

    @Nullable Instant createdAt();

    @Nullable Instant finishedAt();

    @Nullable String id();

    @Nullable String iid();

    <R extends @Nullable Object> @Nullable R job(Function<GitLabCiJobSelector, R> selection);

    @Nullable Integer pendingApprovalCount();

    @Nullable String ref();

    @Nullable String refPath();

    @Nullable String sha();

    @Nullable GitLabDeploymentStatus status();

    @Nullable Boolean tag();

    <R extends @Nullable Object> List<R> tags(Function<GitLabDeploymentTagSelector, R> selection);

    <R extends @Nullable Object> @Nullable R triggerer(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabDeploymentPermissionsSelector, R> selection);

    @Nullable String webPath();
}
