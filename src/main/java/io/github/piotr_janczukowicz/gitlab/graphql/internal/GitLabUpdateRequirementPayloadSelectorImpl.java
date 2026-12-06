package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateRequirementPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateRequirementPayloadSelectorImpl implements GitLabUpdateRequirementPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateRequirementPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R requirement(
            final Function<GitLabRequirementSelector, R> selection) {
        return cursor.object("requirement", child -> selection.apply(new GitLabRequirementSelectorImpl(child)));
    }
}
