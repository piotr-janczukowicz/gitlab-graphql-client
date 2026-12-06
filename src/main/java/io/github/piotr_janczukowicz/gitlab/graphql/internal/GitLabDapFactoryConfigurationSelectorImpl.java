package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryAutoReviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactorySyncResultSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDapFactoryConfigurationSelectorImpl implements GitLabDapFactoryConfigurationSelector {

    private final Cursor cursor;

    GitLabDapFactoryConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R autoReview(final Function<GitLabDapFactoryAutoReviewSelector, R> selection) {
        return cursor.requiredObject(
                "autoReview", child -> selection.apply(new GitLabDapFactoryAutoReviewSelectorImpl(child)));
    }

    @Override
    public @Nullable String content() {
        return cursor.scalar("content", LeafType.STRING);
    }

    @Override
    public @Nullable String defaultBranch() {
        return cursor.scalar("defaultBranch", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> errors(
            final Function<GitLabDapFactoryValidationMessageSelector, R> selection) {
        return cursor.requiredList(
                "errors", child -> selection.apply(new GitLabDapFactoryValidationMessageSelectorImpl(child)));
    }

    @Override
    public boolean exists() {
        return cursor.requiredScalar("exists", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String lastCommitId() {
        return cursor.scalar("lastCommitId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastSync(
            final Function<GitLabDapFactorySyncResultSelector, R> selection) {
        return cursor.object("lastSync", child -> selection.apply(new GitLabDapFactorySyncResultSelectorImpl(child)));
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> warnings(
            final Function<GitLabDapFactoryValidationMessageSelector, R> selection) {
        return cursor.requiredList(
                "warnings", child -> selection.apply(new GitLabDapFactoryValidationMessageSelectorImpl(child)));
    }
}
