package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUsersQueuedForRolePromotionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUsersQueuedForRolePromotionSelectorImpl implements GitLabUsersQueuedForRolePromotionSelector {

    private final Cursor cursor;

    GitLabUsersQueuedForRolePromotionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R newAccessLevel(
            final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.object("newAccessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
