package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecretsManagerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGroupSecretsManagerSelectorImpl implements GitLabGroupSecretsManagerSelector {

    private final Cursor cursor;

    GitLabGroupSecretsManagerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public boolean readOnly() {
        return cursor.requiredScalar("readOnly", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabGroupSecretsManagerStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabGroupSecretsManagerStatus::of, GitLabGroupSecretsManagerStatus.PROVISIONING));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabGroupSecretsManagerPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabGroupSecretsManagerPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason writeDenialReason() {
        return cursor.scalar(
                "writeDenialReason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }
}
