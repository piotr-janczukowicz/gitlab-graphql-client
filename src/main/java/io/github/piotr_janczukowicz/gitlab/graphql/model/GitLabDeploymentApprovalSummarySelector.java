package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDeploymentApprovalSummarySelector {

    <R extends @Nullable Object> List<R> rules(
            Function<GitLabProtectedEnvironmentApprovalRuleForSummarySelector, R> selection);

    @Nullable GitLabDeploymentApprovalSummaryStatus status();

    @Nullable Integer totalPendingApprovalCount();

    @Nullable Integer totalRequiredApprovals();
}
