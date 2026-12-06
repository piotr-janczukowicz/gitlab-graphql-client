package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationAnalyzersEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationEntitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSastCiConfigurationAnalyzersEntitySelectorImpl
        implements GitLabSastCiConfigurationAnalyzersEntitySelector {

    private final Cursor cursor;

    GitLabSastCiConfigurationAnalyzersEntitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean enabled() {
        return cursor.scalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String label() {
        return cursor.scalar("label", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> variables(
            final Paging paging, final Function<GitLabSastCiConfigurationEntitySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "variables",
                child -> selection.apply(new GitLabSastCiConfigurationEntitySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
