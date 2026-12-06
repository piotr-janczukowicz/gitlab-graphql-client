package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeAccess;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAccessTokenGranularScopeSelectorImpl implements GitLabAccessTokenGranularScopeSelector {

    private final Cursor cursor;

    GitLabAccessTokenGranularScopeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabAccessTokenGranularScopeAccess access() {
        return cursor.requiredScalar(
                "access",
                LeafType.ofEnum(
                        GitLabAccessTokenGranularScopeAccess::of,
                        GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> permissions(
            final Function<GitLabAccessTokenPermissionSelector, R> selection) {
        return cursor.list("permissions", child -> selection.apply(new GitLabAccessTokenPermissionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
