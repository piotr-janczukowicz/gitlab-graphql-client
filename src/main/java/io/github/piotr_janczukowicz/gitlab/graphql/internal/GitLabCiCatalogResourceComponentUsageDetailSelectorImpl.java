package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentUsageDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceComponentUsageDetailSelectorImpl
        implements GitLabCiCatalogResourceComponentUsageDetailSelector {

    private final Cursor cursor;

    GitLabCiCatalogResourceComponentUsageDetailSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R component(
            final Function<GitLabCiCatalogResourceComponentSelector, R> selection) {
        return cursor.requiredObject(
                "component", child -> selection.apply(new GitLabCiCatalogResourceComponentSelectorImpl(child)));
    }

    @Override
    public LocalDate lastUsedDate() {
        return cursor.requiredScalar("lastUsedDate", LeafType.LOCAL_DATE);
    }

    @Override
    public boolean outdated() {
        return cursor.requiredScalar("outdated", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final Function<GitLabCiCatalogResourceVersionSelector, R> selection) {
        return cursor.object(
                "version", child -> selection.apply(new GitLabCiCatalogResourceVersionSelectorImpl(child)));
    }
}
