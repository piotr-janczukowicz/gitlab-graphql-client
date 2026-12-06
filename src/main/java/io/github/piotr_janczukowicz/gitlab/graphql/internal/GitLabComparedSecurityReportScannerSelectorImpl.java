package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportScannerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabComparedSecurityReportScannerSelectorImpl implements GitLabComparedSecurityReportScannerSelector {

    private final Cursor cursor;

    GitLabComparedSecurityReportScannerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String externalId() {
        return cursor.scalar("externalId", LeafType.STRING);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String vendor() {
        return cursor.scalar("vendor", LeafType.STRING);
    }
}
