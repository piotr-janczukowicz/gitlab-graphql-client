package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastCiConfigurationOptionsEntitySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastUiComponentSize;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSastCiConfigurationEntitySelectorImpl implements GitLabSastCiConfigurationEntitySelector {

    private final Cursor cursor;

    GitLabSastCiConfigurationEntitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String defaultValue() {
        return cursor.scalar("defaultValue", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String field() {
        return cursor.scalar("field", LeafType.STRING);
    }

    @Override
    public @Nullable String label() {
        return cursor.scalar("label", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> options(
            final Paging paging, final Function<GitLabSastCiConfigurationOptionsEntitySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "options",
                child -> selection.apply(new GitLabSastCiConfigurationOptionsEntitySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable GitLabSastUiComponentSize size() {
        return cursor.scalar("size", LeafType.ofEnum(GitLabSastUiComponentSize::of, GitLabSastUiComponentSize.SMALL));
    }

    @Override
    public @Nullable String type() {
        return cursor.scalar("type", LeafType.STRING);
    }

    @Override
    public @Nullable String value() {
        return cursor.scalar("value", LeafType.STRING);
    }
}
