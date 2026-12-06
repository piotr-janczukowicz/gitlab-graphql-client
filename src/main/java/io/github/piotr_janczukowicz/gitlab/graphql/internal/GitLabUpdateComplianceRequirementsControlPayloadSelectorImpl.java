package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateComplianceRequirementsControlPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateComplianceRequirementsControlPayloadSelectorImpl
        implements GitLabUpdateComplianceRequirementsControlPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateComplianceRequirementsControlPayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R requirementsControl(
            final Function<GitLabComplianceRequirementsControlSelector, R> selection) {
        return cursor.object(
                "requirementsControl",
                child -> selection.apply(new GitLabComplianceRequirementsControlSelectorImpl(child)));
    }
}
