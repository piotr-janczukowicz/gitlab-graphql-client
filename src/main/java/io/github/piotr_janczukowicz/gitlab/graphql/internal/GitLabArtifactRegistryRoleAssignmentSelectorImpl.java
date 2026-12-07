package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryAssignedRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRoleAssignmentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRoleAssignmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactRegistryRoleAssignmentSelectorImpl implements GitLabArtifactRegistryRoleAssignmentSelector {

    private final Cursor cursor;

    GitLabArtifactRegistryRoleAssignmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignedRole(
            final Function<GitLabArtifactRegistryAssignedRoleSelector, R> selection) {
        return cursor.object(
                "assignedRole", child -> selection.apply(new GitLabArtifactRegistryAssignedRoleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignee(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("assignee", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R grantedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("grantedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabArtifactRegistryRole inheritedRole() {
        return cursor.scalar(
                "inheritedRole",
                LeafType.ofEnum(GitLabArtifactRegistryRole::of, GitLabArtifactRegistryRole.ARTIFACT_VIEWER));
    }

    @Override
    public String resourceId() {
        return cursor.requiredScalar("resourceId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabArtifactRegistryRole role() {
        return cursor.scalar(
                "role", LeafType.ofEnum(GitLabArtifactRegistryRole::of, GitLabArtifactRegistryRole.ARTIFACT_VIEWER));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactRegistryRoleAssignmentPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactRegistryRoleAssignmentPermissionsSelectorImpl(child)));
    }
}
