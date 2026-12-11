package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableSecretsMigrationCandidateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationScanStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablesSecretsMigrationSelectorImpl implements GitLabCiVariablesSecretsMigrationSelector {

    private final Cursor cursor;

    GitLabCiVariablesSecretsMigrationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> branchOptions() {
        return cursor.requiredScalarList("branchOptions", LeafType.STRING);
    }

    @Override
    public boolean duoAvailable() {
        return cursor.requiredScalar("duoAvailable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> potentialSecrets(
            final Paging paging, final Function<GitLabCiVariableSecretsMigrationCandidateSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "potentialSecrets",
                child -> selection.apply(new GitLabCiVariableSecretsMigrationCandidateSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer remainingSecrets() {
        return cursor.scalar("remainingSecrets", LeafType.INT);
    }

    @Override
    public GitLabCiVariablesSecretsMigrationScanStatus scanStatus() {
        return cursor.requiredScalar(
                "scanStatus",
                LeafType.ofEnum(
                        GitLabCiVariablesSecretsMigrationScanStatus::of,
                        GitLabCiVariablesSecretsMigrationScanStatus.SCANNING));
    }

    @Override
    public @Nullable Instant scannedAt() {
        return cursor.scalar("scannedAt", LeafType.INSTANT);
    }
}
