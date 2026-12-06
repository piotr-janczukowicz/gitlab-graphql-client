package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDefinitionStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCdApplicationFlowDefinitionSelectorImpl implements GitLabCdApplicationFlowDefinitionSelector {

    private final Cursor cursor;

    GitLabCdApplicationFlowDefinitionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R application(
            final Function<GitLabCdApplicationSelector, R> selection) {
        return cursor.object("application", child -> selection.apply(new GitLabCdApplicationSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String definition() {
        return cursor.scalar("definition", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> definitionSteps(
            final Function<GitLabCdDefinitionStepSelector, R> selection) {
        return cursor.list("definitionSteps", child -> selection.apply(new GitLabCdDefinitionStepSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public int version() {
        return cursor.requiredScalar("version", LeafType.INT);
    }
}
