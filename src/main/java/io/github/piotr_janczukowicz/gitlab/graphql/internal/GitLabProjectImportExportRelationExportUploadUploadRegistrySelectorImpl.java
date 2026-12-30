package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGeoRegistryLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectImportExportRelationExportUploadUploadRegistrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRegistryState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStateEnum;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl
        implements GitLabProjectImportExportRelationExportUploadUploadRegistrySelector {

    private final Cursor cursor;

    GitLabProjectImportExportRelationExportUploadUploadRegistrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Boolean checksumMismatch() {
        return cursor.scalar("checksumMismatch", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String dataManagementDetailsPath() {
        return cursor.scalar("dataManagementDetailsPath", LeafType.STRING);
    }

    @Deprecated(since = "17.10")
    @Override
    public @Nullable Boolean forceToRedownload() {
        return cursor.scalar("forceToRedownload", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String lastSyncFailure() {
        return cursor.scalar("lastSyncFailure", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastSyncedAt() {
        return cursor.scalar("lastSyncedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> links(final Function<GitLabGeoRegistryLinkSelector, R> selection) {
        return cursor.list("links", child -> selection.apply(new GitLabGeoRegistryLinkSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean missingOnPrimary() {
        return cursor.scalar("missingOnPrimary", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer modelRecordId() {
        return cursor.scalar("modelRecordId", LeafType.INT);
    }

    @Override
    public String projectImportExportRelationExportUploadUploadId() {
        return cursor.requiredScalar("projectImportExportRelationExportUploadUploadId", LeafType.STRING);
    }

    @Override
    public @Nullable Instant retryAt() {
        return cursor.scalar("retryAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer retryCount() {
        return cursor.scalar("retryCount", LeafType.INT);
    }

    @Override
    public @Nullable GitLabRegistryState state() {
        return cursor.scalar("state", LeafType.ofEnum(GitLabRegistryState::of, GitLabRegistryState.PENDING));
    }

    @Override
    public @Nullable String verificationChecksum() {
        return cursor.scalar("verificationChecksum", LeafType.STRING);
    }

    @Override
    public @Nullable String verificationChecksumMismatched() {
        return cursor.scalar("verificationChecksumMismatched", LeafType.STRING);
    }

    @Override
    public @Nullable String verificationFailure() {
        return cursor.scalar("verificationFailure", LeafType.STRING);
    }

    @Override
    public @Nullable Instant verificationRetryAt() {
        return cursor.scalar("verificationRetryAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer verificationRetryCount() {
        return cursor.scalar("verificationRetryCount", LeafType.INT);
    }

    @Override
    public @Nullable Instant verificationStartedAt() {
        return cursor.scalar("verificationStartedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitLabVerificationStateEnum verificationState() {
        return cursor.scalar(
                "verificationState",
                LeafType.ofEnum(GitLabVerificationStateEnum::of, GitLabVerificationStateEnum.PENDING));
    }

    @Override
    public @Nullable Instant verifiedAt() {
        return cursor.scalar("verifiedAt", LeafType.INSTANT);
    }
}
