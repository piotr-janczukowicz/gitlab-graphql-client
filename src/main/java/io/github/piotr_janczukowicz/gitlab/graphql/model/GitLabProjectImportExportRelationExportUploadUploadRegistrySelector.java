package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabProjectImportExportRelationExportUploadUploadRegistrySelector {

    @Nullable Boolean checksumMismatch();

    @Nullable Instant createdAt();

    @Nullable String dataManagementDetailsPath();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "17.10")
    @Nullable Boolean forceToRedownload();

    String id();

    @Nullable String lastSyncFailure();

    @Nullable Instant lastSyncedAt();

    <R extends @Nullable Object> List<R> links(Function<GitLabGeoRegistryLinkSelector, R> selection);

    @Nullable Boolean missingOnPrimary();

    @Nullable Integer modelRecordId();

    String projectImportExportRelationExportUploadUploadId();

    @Nullable Instant retryAt();

    @Nullable Integer retryCount();

    @Nullable GitLabRegistryState state();

    @Nullable String verificationChecksum();

    @Nullable String verificationChecksumMismatched();

    @Nullable String verificationFailure();

    @Nullable Instant verificationRetryAt();

    @Nullable Integer verificationRetryCount();

    @Nullable Instant verificationStartedAt();

    @Nullable GitLabVerificationStateEnum verificationState();

    @Nullable Instant verifiedAt();
}
