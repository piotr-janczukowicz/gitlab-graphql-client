package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralAssignedRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleAssignmentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleAssignmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRoleAssignmentSelectorImpl implements GitLabArtifactCentralRoleAssignmentSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRoleAssignmentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignedRole(
            final Function<GitLabArtifactCentralAssignedRoleSelector, R> selection) {
        return cursor.object(
                "assignedRole", child -> selection.apply(new GitLabArtifactCentralAssignedRoleSelectorImpl(child)));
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
    public @Nullable GitLabArtifactCentralRole inheritedRole() {
        return cursor.scalar(
                "inheritedRole",
                LeafType.ofEnum(GitLabArtifactCentralRole::of, GitLabArtifactCentralRole.ARTIFACT_VIEWER));
    }

    @Override
    public String resourceId() {
        return cursor.requiredScalar("resourceId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabArtifactCentralRole role() {
        return cursor.scalar(
                "role", LeafType.ofEnum(GitLabArtifactCentralRole::of, GitLabArtifactCentralRole.ARTIFACT_VIEWER));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactCentralRoleAssignmentPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactCentralRoleAssignmentPermissionsSelectorImpl(child)));
    }
}
