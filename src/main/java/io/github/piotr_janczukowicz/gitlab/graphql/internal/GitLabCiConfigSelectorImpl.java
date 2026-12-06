package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStatus;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabCiConfigSelectorImpl implements GitLabCiConfigSelector {

    private final Cursor cursor;

    GitLabCiConfigSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> errors() {
        return cursor.scalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> includes(final Function<GitLabCiConfigIncludeSelector, R> selection) {
        return cursor.list("includes", child -> selection.apply(new GitLabCiConfigIncludeSelectorImpl(child)));
    }

    @Override
    public @Nullable String mergedYaml() {
        return cursor.scalar("mergedYaml", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stages(
            final Paging paging, final Function<GitLabCiConfigStageSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "stages",
                child -> selection.apply(new GitLabCiConfigStageSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable GitLabCiConfigStatus status() {
        return cursor.scalar("status", LeafType.ofEnum(GitLabCiConfigStatus::of, GitLabCiConfigStatus.VALID));
    }

    @Override
    public List<String> warnings() {
        return cursor.scalarList("warnings", LeafType.STRING);
    }
}
