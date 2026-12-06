package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStageSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabCiConfigStageSelectorImpl implements GitLabCiConfigStageSelector {

    private final Cursor cursor;

    GitLabCiConfigStageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groups(
            final Paging paging, final Function<GitLabCiConfigGroupSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "groups",
                child -> selection.apply(new GitLabCiConfigGroupSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }
}
