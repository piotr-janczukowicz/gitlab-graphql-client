package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityReportSummarySectionSelector {

    <R extends @Nullable Object> Connection<R> scannedResources(
            Paging paging, Function<GitLabScannedResourceSelector, R> selection);

    @Nullable Integer scannedResourcesCount();

    @Nullable String scannedResourcesCsvPath();

    <R extends @Nullable Object> Connection<R> scans(Paging paging, Function<GitLabScanSelector, R> selection);

    @Nullable Integer vulnerabilitiesCount();
}
