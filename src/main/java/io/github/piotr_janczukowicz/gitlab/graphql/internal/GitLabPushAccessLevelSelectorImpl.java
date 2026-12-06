package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelDeployKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushAccessLevelSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPushAccessLevelSelectorImpl implements GitLabPushAccessLevelSelector {

    private final Cursor cursor;

    GitLabPushAccessLevelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int accessLevel() {
        return cursor.requiredScalar("accessLevel", LeafType.INT);
    }

    @Override
    public String accessLevelDescription() {
        return cursor.requiredScalar("accessLevelDescription", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R deployKey(
            final Function<GitLabAccessLevelDeployKeySelector, R> selection) {
        return cursor.object("deployKey", child -> selection.apply(new GitLabAccessLevelDeployKeySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabAccessLevelGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabAccessLevelGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R memberRole(final Function<GitLabMemberRoleSelector, R> selection) {
        return cursor.object("memberRole", child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabAccessLevelUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabAccessLevelUserSelectorImpl(child)));
    }
}
