package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSecretsManagerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectSecretsManagerSelectorImpl implements GitLabProjectSecretsManagerSelector {

    private final Cursor cursor;

    GitLabProjectSecretsManagerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigration(
            final Function<GitLabCiVariablesSecretsMigrationSelector, R> selection) {
        return cursor.object(
                "ciVariablesSecretsMigration",
                child -> selection.apply(new GitLabCiVariablesSecretsMigrationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ciVariablesSecretsMigrationRun(
            final Function<GitLabCiVariablesSecretsMigrationRunSelector, R> selection) {
        return cursor.object(
                "ciVariablesSecretsMigrationRun",
                child -> selection.apply(new GitLabCiVariablesSecretsMigrationRunSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean readOnly() {
        return cursor.requiredScalar("readOnly", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabProjectSecretsManagerStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitLabProjectSecretsManagerStatus::of, GitLabProjectSecretsManagerStatus.PROVISIONING));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabProjectSecretsManagerPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabProjectSecretsManagerPermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason writeDenialReason() {
        return cursor.scalar(
                "writeDenialReason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }
}
