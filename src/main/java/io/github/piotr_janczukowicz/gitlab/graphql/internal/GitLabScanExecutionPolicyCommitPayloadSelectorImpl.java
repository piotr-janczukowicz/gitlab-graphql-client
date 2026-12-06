package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicyCommitPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyValidationErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabScanExecutionPolicyCommitPayloadSelectorImpl
        implements GitLabScanExecutionPolicyCommitPayloadSelector {

    private final Cursor cursor;

    GitLabScanExecutionPolicyCommitPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String branch() {
        return cursor.scalar("branch", LeafType.STRING);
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
    public <R extends @Nullable Object> List<R> validationErrors(
            final Function<GitLabSecurityPolicyValidationErrorSelector, R> selection) {
        return cursor.list(
                "validationErrors",
                child -> selection.apply(new GitLabSecurityPolicyValidationErrorSelectorImpl(child)));
    }
}
