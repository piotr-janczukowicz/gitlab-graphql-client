package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCoverageFuzzingCorpusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDetailsTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCoverageFuzzingCorpusSelectorImpl implements GitLabCoverageFuzzingCorpusSelector {

    private final Cursor cursor;

    GitLabCoverageFuzzingCorpusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R packageValue(final Function<GitLabPackageDetailsTypeSelector, R> selection) {
        return cursor.requiredObject(
                "package", child -> selection.apply(new GitLabPackageDetailsTypeSelectorImpl(child)));
    }
}
