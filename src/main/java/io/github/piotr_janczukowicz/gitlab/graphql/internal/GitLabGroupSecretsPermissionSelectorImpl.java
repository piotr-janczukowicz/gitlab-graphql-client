package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagementAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupSecretsPermissionSelectorImpl implements GitLabGroupSecretsPermissionSelector {

    private final Cursor cursor;

    GitLabGroupSecretsPermissionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitLabSecretsManagementAction> actions() {
        return cursor.requiredScalarList(
                "actions", LeafType.ofEnum(GitLabSecretsManagementAction::of, GitLabSecretsManagementAction.READ));
    }

    @Override
    public @Nullable LocalDate expiredAt() {
        return cursor.scalar("expiredAt", LeafType.LOCAL_DATE);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R grantedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("grantedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R principal(final Function<GitLabPrincipalSelector, R> selection) {
        return cursor.requiredObject("principal", child -> selection.apply(new GitLabPrincipalSelectorImpl(child)));
    }
}
