package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableDashboardPanelTooltipSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabCustomizableDashboardPanelTooltipSelectorImpl
        implements GitLabCustomizableDashboardPanelTooltipSelector {

    private final Cursor cursor;

    GitLabCustomizableDashboardPanelTooltipSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionLink() {
        return cursor.scalar("descriptionLink", LeafType.STRING);
    }
}
