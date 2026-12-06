package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPrincipalSelectorImpl implements GitLabPrincipalSelector {

    private final Cursor cursor;

    GitLabPrincipalSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabPrincipalType type() {
        return cursor.requiredScalar("type", LeafType.ofEnum(GitLabPrincipalType::of, GitLabPrincipalType.USER));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable String userRoleId() {
        return cursor.scalar("userRoleId", LeafType.STRING);
    }
}
