package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateComplianceFrameworkPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateComplianceFrameworkPayloadSelectorImpl
        implements GitLabUpdateComplianceFrameworkPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateComplianceFrameworkPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R complianceFramework(
            final Function<GitLabComplianceFrameworkSelector, R> selection) {
        return cursor.object(
                "complianceFramework", child -> selection.apply(new GitLabComplianceFrameworkSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
