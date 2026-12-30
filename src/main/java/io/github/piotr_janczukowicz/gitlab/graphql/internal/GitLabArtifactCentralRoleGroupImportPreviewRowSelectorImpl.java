package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportPreviewRowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportSkipReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImpl
        implements GitLabArtifactCentralRoleGroupImportPreviewRowSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabAccessLevelEnum accessLevel() {
        return cursor.scalar(
                "accessLevel", LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public @Nullable GitLabArtifactCentralRole existingRole() {
        return cursor.scalar(
                "existingRole",
                LeafType.ofEnum(GitLabArtifactCentralRole::of, GitLabArtifactCentralRole.ARTIFACT_VIEWER));
    }

    @Override
    public @Nullable GitLabArtifactCentralRole proposedRole() {
        return cursor.scalar(
                "proposedRole",
                LeafType.ofEnum(GitLabArtifactCentralRole::of, GitLabArtifactCentralRole.ARTIFACT_VIEWER));
    }

    @Override
    public String resourceId() {
        return cursor.requiredScalar("resourceId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabArtifactCentralRoleGroupImportSkipReason skipReason() {
        return cursor.scalar(
                "skipReason",
                LeafType.ofEnum(
                        GitLabArtifactCentralRoleGroupImportSkipReason::of,
                        GitLabArtifactCentralRoleGroupImportSkipReason.INVITE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
