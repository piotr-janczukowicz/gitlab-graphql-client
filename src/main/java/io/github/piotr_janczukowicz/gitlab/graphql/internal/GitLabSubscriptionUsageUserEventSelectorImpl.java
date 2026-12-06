package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageEventLocationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageUserEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSubscriptionUsageUserEventSelectorImpl implements GitLabSubscriptionUsageUserEventSelector {

    private final Cursor cursor;

    GitLabSubscriptionUsageUserEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean billable() {
        return cursor.scalar("billable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Double creditsUsed() {
        return cursor.scalar("creditsUsed", LeafType.FLOAT);
    }

    @Deprecated(since = "19.6")
    @Override
    public @Nullable String eventType() {
        return cursor.scalar("eventType", LeafType.STRING);
    }

    @Override
    public @Nullable String flowType() {
        return cursor.scalar("flowType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R location(
            final Function<GitLabSubscriptionUsageEventLocationSelector, R> selection) {
        return cursor.object(
                "location", child -> selection.apply(new GitLabSubscriptionUsageEventLocationSelectorImpl(child)));
    }

    @Override
    public @Nullable String locationId() {
        return cursor.scalar("locationId", LeafType.STRING);
    }

    @Override
    public @Nullable String sessionLink() {
        return cursor.scalar("sessionLink", LeafType.STRING);
    }

    @Override
    public @Nullable String skipReason() {
        return cursor.scalar("skipReason", LeafType.STRING);
    }

    @Override
    public @Nullable Instant timestamp() {
        return cursor.scalar("timestamp", LeafType.INSTANT);
    }
}
