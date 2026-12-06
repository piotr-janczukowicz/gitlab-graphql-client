package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationAnalyzersEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSastCiConfigurationSelectorImpl implements GitLabSastCiConfigurationSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabSastCiConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> analyzers(
            final Paging paging, final Function<GitLabSastCiConfigurationAnalyzersEntitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "analyzers",
                child -> selection.apply(new GitLabSastCiConfigurationAnalyzersEntitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> global(
            final Paging paging, final Function<GitLabSastCiConfigurationEntitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "global",
                child -> selection.apply(new GitLabSastCiConfigurationEntitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipeline(
            final Paging paging, final Function<GitLabSastCiConfigurationEntitySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pipeline",
                child -> selection.apply(new GitLabSastCiConfigurationEntitySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
