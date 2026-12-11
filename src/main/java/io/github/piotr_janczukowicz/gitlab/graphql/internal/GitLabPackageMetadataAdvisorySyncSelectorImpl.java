package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabPackageMetadataAdvisorySyncSelectorImpl implements GitLabPackageMetadataAdvisorySyncSelector {

    private final Cursor cursor;

    GitLabPackageMetadataAdvisorySyncSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant lastSyncedAt() {
        return cursor.scalar("lastSyncedAt", LeafType.INSTANT);
    }

    @Override
    public String purlType() {
        return cursor.requiredScalar("purlType", LeafType.STRING);
    }

    @Override
    public GitLabPackageMetadataAdvisorySyncState status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabPackageMetadataAdvisorySyncState::of, GitLabPackageMetadataAdvisorySyncState.DISABLED));
    }
}
