package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceConnectedAgentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceConnectedAgentSelectorImpl implements GitLabAiGovernanceConnectedAgentSelector {

    private final Cursor cursor;

    GitLabAiGovernanceConnectedAgentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int activeCount() {
        return cursor.requiredScalar("activeCount", LeafType.INT);
    }

    @Override
    public String agentType() {
        return cursor.requiredScalar("agentType", LeafType.STRING);
    }

    @Override
    public int identityCount() {
        return cursor.requiredScalar("identityCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant lastSessionAt() {
        return cursor.scalar("lastSessionAt", LeafType.INSTANT);
    }

    @Override
    public int revokedCount() {
        return cursor.requiredScalar("revokedCount", LeafType.INT);
    }

    @Override
    public int sessionCount() {
        return cursor.requiredScalar("sessionCount", LeafType.INT);
    }

    @Override
    public int userCount() {
        return cursor.requiredScalar("userCount", LeafType.INT);
    }
}
