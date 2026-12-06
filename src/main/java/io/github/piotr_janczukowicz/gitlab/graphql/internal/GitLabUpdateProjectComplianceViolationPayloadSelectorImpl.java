package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateProjectComplianceViolationPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateProjectComplianceViolationPayloadSelectorImpl
        implements GitLabUpdateProjectComplianceViolationPayloadSelector {

    private final Cursor cursor;

    GitLabUpdateProjectComplianceViolationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R complianceViolation(
            final Function<GitLabProjectComplianceViolationSelector, R> selection) {
        return cursor.object(
                "complianceViolation",
                child -> selection.apply(new GitLabProjectComplianceViolationSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
