package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentApprovalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsApprovalStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDeploymentApprovalSelectorImpl implements GitLabDeploymentApprovalSelector {

    private final Cursor cursor;

    GitLabDeploymentApprovalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String comment() {
        return cursor.scalar("comment", LeafType.STRING);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabDeploymentsApprovalStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabDeploymentsApprovalStatus::of, GitLabDeploymentsApprovalStatus.APPROVED));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
