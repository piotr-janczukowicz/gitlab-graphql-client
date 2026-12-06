package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScannedResourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityReportSummarySectionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityReportSummarySectionSelectorImpl implements GitLabSecurityReportSummarySectionSelector {

    private final Cursor cursor;

    GitLabSecurityReportSummarySectionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> scannedResources(
            final Paging paging, final Function<GitLabScannedResourceSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "scannedResources",
                child -> selection.apply(new GitLabScannedResourceSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer scannedResourcesCount() {
        return cursor.scalar("scannedResourcesCount", LeafType.INT);
    }

    @Override
    public @Nullable String scannedResourcesCsvPath() {
        return cursor.scalar("scannedResourcesCsvPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> scans(
            final Paging paging, final Function<GitLabScanSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "scans",
                child -> selection.apply(new GitLabScanSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer vulnerabilitiesCount() {
        return cursor.scalar("vulnerabilitiesCount", LeafType.INT);
    }
}
