package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminClearDuoAvailabilityPayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoAvailability;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabAdminClearDuoAvailabilityPayloadSelectorImpl
        implements GitLabAdminClearDuoAvailabilityPayloadSelector {

    private final Cursor cursor;

    GitLabAdminClearDuoAvailabilityPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean adminLocked() {
        return cursor.scalar("adminLocked", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabDuoAvailability availability() {
        return cursor.scalar(
                "availability", LeafType.ofEnum(GitLabDuoAvailability::of, GitLabDuoAvailability.ALWAYS_ON));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
