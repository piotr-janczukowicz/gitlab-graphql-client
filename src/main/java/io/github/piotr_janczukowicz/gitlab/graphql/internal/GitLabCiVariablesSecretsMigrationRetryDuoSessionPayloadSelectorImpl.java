package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagerWriteDenialReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImpl
        implements GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelector {

    private final Cursor cursor;

    GitLabCiVariablesSecretsMigrationRetryDuoSessionPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duoSession(
            final Function<GitLabCiVariablesSecretsMigrationDuoSessionSelector, R> selection) {
        return cursor.object(
                "duoSession",
                child -> selection.apply(new GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl(child)));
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
}
