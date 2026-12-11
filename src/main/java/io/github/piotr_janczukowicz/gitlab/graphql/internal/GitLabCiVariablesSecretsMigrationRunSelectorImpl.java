package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationDuoSessionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariablesSecretsMigrationRunState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiVariablesSecretsMigrationRunSelectorImpl implements GitLabCiVariablesSecretsMigrationRunSelector {

    private final Cursor cursor;

    GitLabCiVariablesSecretsMigrationRunSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int createdCount() {
        return cursor.requiredScalar("createdCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> duoSessions(
            final Function<GitLabCiVariablesSecretsMigrationDuoSessionSelector, R> selection) {
        return cursor.requiredList(
                "duoSessions",
                child -> selection.apply(new GitLabCiVariablesSecretsMigrationDuoSessionSelectorImpl(child)));
    }

    @Override
    public int failedCount() {
        return cursor.requiredScalar("failedCount", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> items(
            final Paging paging, final Function<GitLabCiVariablesSecretsMigrationItemSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "items",
                child -> selection.apply(new GitLabCiVariablesSecretsMigrationItemSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public GitLabCiVariablesSecretsMigrationRunState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(
                        GitLabCiVariablesSecretsMigrationRunState::of,
                        GitLabCiVariablesSecretsMigrationRunState.RUNNING));
    }

    @Override
    public int waitingCount() {
        return cursor.requiredScalar("waitingCount", LeafType.INT);
    }
}
