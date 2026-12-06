package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImpl
        implements GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetTimeTrackingHumanReadableAttributesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String timeEstimate() {
        return cursor.scalar("timeEstimate", LeafType.STRING);
    }

    @Override
    public @Nullable String totalTimeSpent() {
        return cursor.scalar("totalTimeSpent", LeafType.STRING);
    }
}
