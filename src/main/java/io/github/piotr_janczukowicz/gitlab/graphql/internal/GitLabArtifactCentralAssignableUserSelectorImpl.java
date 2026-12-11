package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralAssignableUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRole;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralAssignableUserSelectorImpl implements GitLabArtifactCentralAssignableUserSelector {

    private final Cursor cursor;

    GitLabArtifactCentralAssignableUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabArtifactCentralRole inheritedRole() {
        return cursor.scalar(
                "inheritedRole",
                LeafType.ofEnum(GitLabArtifactCentralRole::of, GitLabArtifactCentralRole.ARTIFACT_VIEWER));
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
