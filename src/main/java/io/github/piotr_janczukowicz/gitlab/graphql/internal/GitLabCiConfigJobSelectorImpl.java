package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobRestrictionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigNeedSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabCiConfigJobSelectorImpl implements GitLabCiConfigJobSelector {

    private final Cursor cursor;

    GitLabCiConfigJobSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> afterScript() {
        return cursor.scalarList("afterScript", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean allowFailure() {
        return cursor.scalar("allowFailure", LeafType.BOOLEAN);
    }

    @Override
    public List<String> beforeScript() {
        return cursor.scalarList("beforeScript", LeafType.STRING);
    }

    @Override
    public @Nullable String environment() {
        return cursor.scalar("environment", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R except(
            final Function<GitLabCiConfigJobRestrictionSelector, R> selection) {
        return cursor.object("except", child -> selection.apply(new GitLabCiConfigJobRestrictionSelectorImpl(child)));
    }

    @Override
    public @Nullable String groupName() {
        return cursor.scalar("groupName", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> needs(
            final Paging paging, final Function<GitLabCiConfigNeedSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "needs",
                child -> selection.apply(new GitLabCiConfigNeedSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R only(
            final Function<GitLabCiConfigJobRestrictionSelector, R> selection) {
        return cursor.object("only", child -> selection.apply(new GitLabCiConfigJobRestrictionSelectorImpl(child)));
    }

    @Override
    public List<String> script() {
        return cursor.scalarList("script", LeafType.STRING);
    }

    @Override
    public @Nullable String stage() {
        return cursor.scalar("stage", LeafType.STRING);
    }

    @Override
    public List<String> tags() {
        return cursor.scalarList("tags", LeafType.STRING);
    }

    @Override
    public @Nullable String when() {
        return cursor.scalar("when", LeafType.STRING);
    }
}
