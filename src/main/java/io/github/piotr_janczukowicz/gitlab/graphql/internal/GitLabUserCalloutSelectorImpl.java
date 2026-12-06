package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutFeatureNameEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCalloutSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabUserCalloutSelectorImpl implements GitLabUserCalloutSelector {

    private final Cursor cursor;

    GitLabUserCalloutSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant dismissedAt() {
        return cursor.scalar("dismissedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabUserCalloutFeatureNameEnum featureName() {
        return cursor.scalar(
                "featureName",
                LeafType.ofEnum(
                        GitLabUserCalloutFeatureNameEnum::of,
                        GitLabUserCalloutFeatureNameEnum.GKE_CLUSTER_INTEGRATION));
    }
}
