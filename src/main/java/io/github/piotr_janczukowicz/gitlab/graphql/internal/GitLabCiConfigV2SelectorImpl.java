package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStageV2Selector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiConfigV2SelectorImpl implements GitLabCiConfigV2Selector {

    private final Cursor cursor;

    GitLabCiConfigV2SelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> List<R> stages(final Function<GitLabCiConfigStageV2Selector, R> selection) {
        return cursor.list("stages", child -> selection.apply(new GitLabCiConfigStageV2SelectorImpl(child)));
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
