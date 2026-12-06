package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineMinimalAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPipelineMinimalAccessSelectorImpl implements GitLabPipelineMinimalAccessSelector {

    private final Cursor cursor;

    GitLabPipelineMinimalAccessSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String iid() {
        return cursor.scalar("iid", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final Function<GitLabProjectInterfaceSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectInterfaceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
