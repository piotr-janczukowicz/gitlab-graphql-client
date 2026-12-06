package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDapFactorySyncResultSelectorImpl implements GitLabDapFactorySyncResultSelector {

    private final Cursor cursor;

    GitLabDapFactorySyncResultSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> adoptedStages() {
        return cursor.requiredScalarList("adoptedStages", LeafType.STRING);
    }

    @Override
    public @Nullable String commitSha() {
        return cursor.scalar("commitSha", LeafType.STRING);
    }

    @Override
    public List<String> createdStages() {
        return cursor.requiredScalarList("createdStages", LeafType.STRING);
    }

    @Override
    public List<String> deletedStages() {
        return cursor.requiredScalarList("deletedStages", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(
            final Function<GitLabDapFactoryValidationMessageSelector, R> selection) {
        return cursor.requiredList(
                "errors", child -> selection.apply(new GitLabDapFactoryValidationMessageSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> failedStages(
            final Function<GitLabDapFactoryValidationMessageSelector, R> selection) {
        return cursor.requiredList(
                "failedStages", child -> selection.apply(new GitLabDapFactoryValidationMessageSelectorImpl(child)));
    }

    @Override
    public GitLabDapFactorySyncStatus status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitLabDapFactorySyncStatus::of, GitLabDapFactorySyncStatus.SYNCED));
    }

    @Override
    public @Nullable Instant syncedAt() {
        return cursor.scalar("syncedAt", LeafType.INSTANT);
    }

    @Override
    public List<String> updatedStages() {
        return cursor.requiredScalarList("updatedStages", LeafType.STRING);
    }
}
