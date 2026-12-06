package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeploymentSelectorImpl implements GitLabDeploymentSelector {

    private final Cursor cursor;

    GitLabDeploymentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R approvalSummary(
            final Function<GitLabDeploymentApprovalSummarySelector, R> selection) {
        return cursor.object(
                "approvalSummary", child -> selection.apply(new GitLabDeploymentApprovalSummarySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> approvals(
            final Function<GitLabDeploymentApprovalSelector, R> selection) {
        return cursor.list("approvals", child -> selection.apply(new GitLabDeploymentApprovalSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Instant finishedAt() {
        return cursor.scalar("finishedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String iid() {
        return cursor.scalar("iid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R job(final Function<GitLabCiJobSelector, R> selection) {
        return cursor.object("job", child -> selection.apply(new GitLabCiJobSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer pendingApprovalCount() {
        return cursor.scalar("pendingApprovalCount", LeafType.INT);
    }

    @Override
    public @Nullable String ref() {
        return cursor.scalar("ref", LeafType.STRING);
    }

    @Override
    public @Nullable String refPath() {
        return cursor.scalar("refPath", LeafType.STRING);
    }

    @Override
    public @Nullable String sha() {
        return cursor.scalar("sha", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabDeploymentStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabDeploymentStatus::of, GitLabDeploymentStatus.CREATED));
    }

    @Override
    public @Nullable Boolean tag() {
        return cursor.scalar("tag", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> tags(final Function<GitLabDeploymentTagSelector, R> selection) {
        return cursor.list("tags", child -> selection.apply(new GitLabDeploymentTagSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R triggerer(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("triggerer", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabDeploymentPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabDeploymentPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String webPath() {
        return cursor.scalar("webPath", LeafType.STRING);
    }
}
