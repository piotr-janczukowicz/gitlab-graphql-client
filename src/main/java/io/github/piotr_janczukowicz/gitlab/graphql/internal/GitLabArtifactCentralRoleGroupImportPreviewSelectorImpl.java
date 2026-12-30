package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportPreviewRowSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRoleGroupImportPreviewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRoleGroupImportPreviewSelectorImpl
        implements GitLabArtifactCentralRoleGroupImportPreviewSelector {

    private final Cursor cursor;

    GitLabArtifactCentralRoleGroupImportPreviewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int assignmentCount() {
        return cursor.requiredScalar("assignmentCount", LeafType.INT);
    }

    @Override
    public boolean limitExceeded() {
        return cursor.requiredScalar("limitExceeded", LeafType.BOOLEAN);
    }

    @Override
    public int maxAssignments() {
        return cursor.requiredScalar("maxAssignments", LeafType.INT);
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> rows(
            final Function<GitLabArtifactCentralRoleGroupImportPreviewRowSelector, R> selection) {
        return cursor.list(
                "rows",
                child -> selection.apply(new GitLabArtifactCentralRoleGroupImportPreviewRowSelectorImpl(child)));
    }
}
