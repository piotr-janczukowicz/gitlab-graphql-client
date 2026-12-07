package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageUnavailableReason;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabAiGovernanceSessionUsageSelectorImpl implements GitLabAiGovernanceSessionUsageSelector {

    private final Cursor cursor;

    GitLabAiGovernanceSessionUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double credits() {
        return cursor.scalar("credits", LeafType.FLOAT);
    }

    @Override
    public @Nullable String primaryModel() {
        return cursor.scalar("primaryModel", LeafType.STRING);
    }

    @Override
    public GitLabAiGovernanceSessionUsageStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabAiGovernanceSessionUsageStatus::of, GitLabAiGovernanceSessionUsageStatus.AVAILABLE));
    }

    @Override
    public @Nullable GitLabAiGovernanceSessionUsageUnavailableReason unavailableReason() {
        return cursor.scalar(
                "unavailableReason",
                LeafType.ofEnum(
                        GitLabAiGovernanceSessionUsageUnavailableReason::of,
                        GitLabAiGovernanceSessionUsageUnavailableReason.NOT_BILLED));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
