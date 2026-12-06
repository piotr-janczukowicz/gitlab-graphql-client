package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentApprovalRuleForSummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeploymentApprovalSummarySelectorImpl implements GitLabDeploymentApprovalSummarySelector {

    private final Cursor cursor;

    GitLabDeploymentApprovalSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> rules(
            final Function<GitLabProtectedEnvironmentApprovalRuleForSummarySelector, R> selection) {
        return cursor.list(
                "rules",
                child -> selection.apply(new GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabDeploymentApprovalSummaryStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(
                        GitLabDeploymentApprovalSummaryStatus::of, GitLabDeploymentApprovalSummaryStatus.APPROVED));
    }

    @Override
    public @Nullable Integer totalPendingApprovalCount() {
        return cursor.scalar("totalPendingApprovalCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer totalRequiredApprovals() {
        return cursor.scalar("totalRequiredApprovals", LeafType.INT);
    }
}
