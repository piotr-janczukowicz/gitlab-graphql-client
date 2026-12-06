package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDefinitionStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdDefinitionStepSelectorImpl implements GitLabCdDefinitionStepSelector {

    private final Cursor cursor;

    GitLabCdDefinitionStepSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitLabCdEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitLabCdEnvironmentSelectorImpl(child)));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabJson params() {
        return cursor.scalar("params", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public @Nullable String parentPath() {
        return cursor.scalar("parentPath", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public String stepType() {
        return cursor.requiredScalar("stepType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> steps(final Function<GitLabCdDefinitionStepSelector, R> selection) {
        return cursor.list("steps", child -> selection.apply(new GitLabCdDefinitionStepSelectorImpl(child)));
    }
}
