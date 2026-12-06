package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationDisabledReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnthropicComplianceIntegrationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAnthropicComplianceIntegrationSelectorImpl implements GitLabAnthropicComplianceIntegrationSelector {

    private final Cursor cursor;

    GitLabAnthropicComplianceIntegrationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabAnthropicComplianceIntegrationDisabledReason disabledReason() {
        return cursor.scalar(
                "disabledReason",
                LeafType.ofEnum(
                        GitLabAnthropicComplianceIntegrationDisabledReason::of,
                        GitLabAnthropicComplianceIntegrationDisabledReason.INVALID_KEY));
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant lastSuccessfulSyncAt() {
        return cursor.scalar("lastSuccessfulSyncAt", LeafType.INSTANT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
