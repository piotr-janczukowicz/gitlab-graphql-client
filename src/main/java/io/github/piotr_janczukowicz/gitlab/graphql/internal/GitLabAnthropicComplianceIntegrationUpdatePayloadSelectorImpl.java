package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationUpdatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAnthropicComplianceIntegrationUpdatePayloadSelectorImpl
        implements GitLabAnthropicComplianceIntegrationUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabAnthropicComplianceIntegrationUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R anthropicComplianceIntegration(
            final Function<GitLabAnthropicComplianceIntegrationSelector, R> selection) {
        return cursor.object(
                "anthropicComplianceIntegration",
                child -> selection.apply(new GitLabAnthropicComplianceIntegrationSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabAnthropicComplianceIntegrationErrorReason errorReason() {
        return cursor.scalar(
                "errorReason",
                LeafType.ofEnum(
                        GitLabAnthropicComplianceIntegrationErrorReason::of,
                        GitLabAnthropicComplianceIntegrationErrorReason.INVALID_KEY));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
