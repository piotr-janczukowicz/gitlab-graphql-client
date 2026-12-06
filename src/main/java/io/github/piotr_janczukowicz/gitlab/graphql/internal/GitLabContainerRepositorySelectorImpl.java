package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryCleanupStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositorySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerRepositorySelectorImpl implements GitLabContainerRepositorySelector {

    private final Cursor cursor;

    GitLabContainerRepositorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabContainerRepositoryCleanupStatus expirationPolicyCleanupStatus() {
        return cursor.scalar(
                "expirationPolicyCleanupStatus",
                LeafType.ofEnum(
                        GitLabContainerRepositoryCleanupStatus::of,
                        GitLabContainerRepositoryCleanupStatus.UNSCHEDULED));
    }

    @Override
    public @Nullable Instant expirationPolicyStartedAt() {
        return cursor.scalar("expirationPolicyStartedAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer lastCleanupDeletedTagsCount() {
        return cursor.scalar("lastCleanupDeletedTagsCount", LeafType.INT);
    }

    @Override
    public String location() {
        return cursor.requiredScalar("location", LeafType.STRING);
    }

    @Deprecated(since = "17.0")
    @Override
    public String migrationState() {
        return cursor.requiredScalar("migrationState", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean protectionRuleExists() {
        return cursor.requiredScalar("protectionRuleExists", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabContainerRepositoryStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabContainerRepositoryStatus::of, GitLabContainerRepositoryStatus.DELETE_SCHEDULED));
    }

    @Override
    public int tagsCount() {
        return cursor.requiredScalar("tagsCount", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabContainerRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabContainerRepositoryPermissionsSelectorImpl(child)));
    }
}
