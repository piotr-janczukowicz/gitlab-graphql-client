package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationStartErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImpl
        implements GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelector {

    private final Cursor cursor;

    GitLabCiVariablesSecretsMigrationStartWithDuoPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabCiVariablesSecretsMigrationStartErrorReason errorReason() {
        return cursor.scalar(
                "errorReason",
                LeafType.ofEnum(
                        GitLabCiVariablesSecretsMigrationStartErrorReason::of,
                        GitLabCiVariablesSecretsMigrationStartErrorReason.RUN_IN_PROGRESS));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabSecretsManagerWriteDenialReason reason() {
        return cursor.scalar(
                "reason",
                LeafType.ofEnum(
                        GitLabSecretsManagerWriteDenialReason::of, GitLabSecretsManagerWriteDenialReason.INELIGIBLE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R run(
            final Function<GitLabCiVariablesSecretsMigrationRunSelector, R> selection) {
        return cursor.object(
                "run", child -> selection.apply(new GitLabCiVariablesSecretsMigrationRunSelectorImpl(child)));
    }
}
