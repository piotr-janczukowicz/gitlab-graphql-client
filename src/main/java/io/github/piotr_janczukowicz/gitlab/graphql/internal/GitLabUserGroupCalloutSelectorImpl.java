package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutFeatureName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserGroupCalloutSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabUserGroupCalloutSelectorImpl implements GitLabUserGroupCalloutSelector {

    private final Cursor cursor;

    GitLabUserGroupCalloutSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant dismissedAt() {
        return cursor.requiredScalar("dismissedAt", LeafType.INSTANT);
    }

    @Override
    public GitLabUserGroupCalloutFeatureName featureName() {
        return cursor.requiredScalar(
                "featureName",
                LeafType.ofEnum(
                        GitLabUserGroupCalloutFeatureName::of,
                        GitLabUserGroupCalloutFeatureName.APPROACHING_SEAT_COUNT_THRESHOLD));
    }

    @Override
    public String groupId() {
        return cursor.requiredScalar("groupId", LeafType.STRING);
    }
}
