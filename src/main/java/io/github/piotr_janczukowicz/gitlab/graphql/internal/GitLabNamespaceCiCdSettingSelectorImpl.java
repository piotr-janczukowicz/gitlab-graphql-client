package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceCiCdSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabNamespaceCiCdSettingSelectorImpl implements GitLabNamespaceCiCdSettingSelector {

    private final Cursor cursor;

    GitLabNamespaceCiCdSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean allowStaleRunnerPruning() {
        return cursor.scalar("allowStaleRunnerPruning", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.object("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }
}
