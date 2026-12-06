package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentUsageDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceProjectUsageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceProjectUsageSelectorImpl implements GitLabCiCatalogResourceProjectUsageSelector {

    private final Cursor cursor;

    GitLabCiCatalogResourceProjectUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> componentsUsed(
            final Function<GitLabCiCatalogResourceComponentUsageDetailSelector, R> selection) {
        return cursor.requiredList(
                "componentsUsed",
                child -> selection.apply(new GitLabCiCatalogResourceComponentUsageDetailSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }
}
