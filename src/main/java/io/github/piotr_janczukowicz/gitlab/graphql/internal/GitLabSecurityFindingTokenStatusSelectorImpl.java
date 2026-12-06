package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityFindingTokenStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityFindingTokenStatusState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityFindingTokenStatusSelectorImpl implements GitLabSecurityFindingTokenStatusSelector {

    private final Cursor cursor;

    GitLabSecurityFindingTokenStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastVerifiedAt() {
        return cursor.scalar("lastVerifiedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabVulnerabilityFindingTokenStatusState status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabVulnerabilityFindingTokenStatusState::of,
                        GitLabVulnerabilityFindingTokenStatusState.UNKNOWN));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
