package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesCleanupPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitLabPackagesCleanupPolicySelectorImpl implements GitLabPackagesCleanupPolicySelector {

    private final Cursor cursor;

    GitLabPackagesCleanupPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer deleteGenericPackagesNotDownloadedInDays() {
        return cursor.scalar("deleteGenericPackagesNotDownloadedInDays", LeafType.INT);
    }

    @Override
    public GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum keepNDuplicatedPackageFiles() {
        return cursor.requiredScalar(
                "keepNDuplicatedPackageFiles",
                LeafType.ofEnum(
                        GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum::of,
                        GitLabPackagesCleanupKeepDuplicatedPackageFilesEnum.ALL_PACKAGE_FILES));
    }

    @Override
    public @Nullable Instant nextRunAt() {
        return cursor.scalar("nextRunAt", LeafType.INSTANT);
    }
}
