package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiCatalogResourceComponentUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

final class GitLabCiCatalogResourceComponentUsageSelectorImpl implements GitLabCiCatalogResourceComponentUsageSelector {

    private final Cursor cursor;

    GitLabCiCatalogResourceComponentUsageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate lastUsedDate() {
        return cursor.scalar("lastUsedDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }
}
