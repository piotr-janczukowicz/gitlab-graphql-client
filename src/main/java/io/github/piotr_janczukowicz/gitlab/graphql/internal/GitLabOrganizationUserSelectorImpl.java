package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserBadgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabOrganizationUserSelectorImpl implements GitLabOrganizationUserSelector {

    private final Cursor cursor;

    GitLabOrganizationUserSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R accessLevel(
            final Function<GitLabOrganizationUserAccessSelector, R> selection) {
        return cursor.object(
                "accessLevel", child -> selection.apply(new GitLabOrganizationUserAccessSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> badges(
            final Function<GitLabOrganizationUserBadgeSelector, R> selection) {
        return cursor.list("badges", child -> selection.apply(new GitLabOrganizationUserBadgeSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean isLastOwner() {
        return cursor.scalar("isLastOwner", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabOrganizationUserPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabOrganizationUserPermissionsSelectorImpl(child)));
    }
}
