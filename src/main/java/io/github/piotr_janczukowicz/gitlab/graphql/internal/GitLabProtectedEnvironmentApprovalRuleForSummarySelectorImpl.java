package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummaryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentApprovalRuleForSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImpl
        implements GitLabProtectedEnvironmentApprovalRuleForSummarySelector {

    private final Cursor cursor;

    GitLabProtectedEnvironmentApprovalRuleForSummarySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R accessLevel(
            final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.object("accessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> approvals(
            final Function<GitLabDeploymentApprovalSelector, R> selection) {
        return cursor.list("approvals", child -> selection.apply(new GitLabDeploymentApprovalSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer approvedCount() {
        return cursor.scalar("approvedCount", LeafType.INT);
    }

    @Override
    public @Nullable Boolean canApprove() {
        return cursor.scalar("canApprove", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer pendingApprovalCount() {
        return cursor.scalar("pendingApprovalCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer requiredApprovals() {
        return cursor.scalar("requiredApprovals", LeafType.INT);
    }

    @Override
    public @Nullable GitLabDeploymentApprovalSummaryStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(
                        GitLabDeploymentApprovalSummaryStatus::of, GitLabDeploymentApprovalSummaryStatus.APPROVED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
