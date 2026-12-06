package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProtectedEnvironmentApprovalRuleForSummarySelector {

    <R extends @Nullable Object> @Nullable R accessLevel(Function<GitLabAccessLevelSelector, R> selection);

    <R extends @Nullable Object> List<R> approvals(Function<GitLabDeploymentApprovalSelector, R> selection);

    @Nullable Integer approvedCount();

    @Nullable Boolean canApprove();

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    @Nullable Integer pendingApprovalCount();

    @Nullable Integer requiredApprovals();

    @Nullable GitLabDeploymentApprovalSummaryStatus status();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
