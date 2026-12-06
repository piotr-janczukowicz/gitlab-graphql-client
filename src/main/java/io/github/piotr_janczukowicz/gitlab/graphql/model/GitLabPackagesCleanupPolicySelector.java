package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabPackagesCleanupPolicySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer deleteGenericPackagesNotDownloadedInDays();

    GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum keepNDuplicatedPackageFiles();

    @Nullable Instant nextRunAt();
}
