package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralAssignableUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralCurrentUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsImagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsPackagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRpmSettingsDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositoryAssociationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralVersionDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabArtifactCentralRepositoryDetailsSelectorImpl
        implements GitLabArtifactCentralRepositoryDetailsSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ID_NON_NULL = "ID!";
    private static final String TYPE_TIME = "Time";
    private static final String PARAM_SEARCH = "search";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_ID = "id";
    private static final String PARAM_ARTIFACT_ID = "artifactId";

    private final Cursor cursor;

    GitLabArtifactCentralRepositoryDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitLabArtifactCentralArtifactFilter> artifactFilters() {
        return cursor.requiredScalarList(
                "artifactFilters",
                LeafType.ofEnum(GitLabArtifactCentralArtifactFilter::of, GitLabArtifactCentralArtifactFilter.NAME));
    }

    @Override
    public BigInteger artifactsCount() {
        return cursor.requiredScalar("artifactsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignableUsers(
            final String search,
            final Paging paging,
            final Function<GitLabArtifactCentralAssignableUserSelector, R> selection) {
        requireNonNull(search, PARAM_SEARCH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "assignableUsers",
                child -> selection.apply(new GitLabArtifactCentralAssignableUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, "String!", search));
    }

    @Override
    public @Nullable Instant createdAt() {
        return cursor.scalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R createdBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("createdBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R currentUserAccess(
            final Function<GitLabArtifactCentralCurrentUserAccessSelector, R> selection) {
        return cursor.object(
                "currentUserAccess",
                child -> selection.apply(new GitLabArtifactCentralCurrentUserAccessSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R debianSettings(
            final Function<GitLabArtifactCentralDebianSettingsSelector, R> selection) {
        return cursor.object(
                "debianSettings", child -> selection.apply(new GitLabArtifactCentralDebianSettingsSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger downloadsCount() {
        return cursor.scalar("downloadsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public GitLabArtifactCentralRepositoryFormat format() {
        return cursor.requiredScalar(
                "format",
                LeafType.ofEnum(
                        GitLabArtifactCentralRepositoryFormat::of, GitLabArtifactCentralRepositoryFormat.DOCKER));
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R image(
            final String id, final Function<GitLabArtifactCentralImageSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "image",
                child -> selection.apply(new GitLabArtifactCentralImageSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ID_NON_NULL, id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> images(
            final Paging paging,
            final GitLabArtifactCentralRepositoryDetailsImagesFilter filter,
            final Function<GitLabArtifactCentralImageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "images",
                child -> selection.apply(new GitLabArtifactCentralImageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("lastDownloadedBefore", TYPE_TIME, filter.lastDownloadedBefore()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> images(
            final Paging paging, final Function<GitLabArtifactCentralImageSelector, R> selection) {
        return images(
                paging,
                GitLabArtifactCentralRepositoryDetailsImagesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public GitLabArtifactCentralRepositoryKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(GitLabArtifactCentralRepositoryKind::of, GitLabArtifactCentralRepositoryKind.HOSTED));
    }

    @Override
    public @Nullable Instant lastUpdatedAt() {
        return cursor.scalar("lastUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R manifest(
            final String artifactId,
            final String digest,
            final Function<GitLabArtifactCentralManifestDetailsSelector, R> selection) {
        requireNonNull(artifactId, PARAM_ARTIFACT_ID);
        requireNonNull(digest, "digest");
        return cursor.object(
                "manifest",
                child -> selection.apply(new GitLabArtifactCentralManifestDetailsSelectorImpl(child)),
                Argument.of(PARAM_ARTIFACT_ID, TYPE_ID_NON_NULL, artifactId),
                Argument.of("digest", "String!", digest));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageValue(
            final String id, final Function<GitLabArtifactCentralPackageDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "package",
                child -> selection.apply(new GitLabArtifactCentralPackageDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ID_NON_NULL, id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging,
            final GitLabArtifactCentralRepositoryDetailsPackagesFilter filter,
            final Function<GitLabArtifactCentralPackageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "packages",
                child -> selection.apply(new GitLabArtifactCentralPackageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()),
                Argument.of("createdAfter", TYPE_TIME, filter.createdAfter()),
                Argument.of("createdBefore", TYPE_TIME, filter.createdBefore()),
                Argument.of("lastDownloadedBefore", TYPE_TIME, filter.lastDownloadedBefore()),
                Argument.of("sizeMin", "BigInt", filter.sizeMin()),
                Argument.of("sizeMax", "BigInt", filter.sizeMax()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging, final Function<GitLabArtifactCentralPackageSelector, R> selection) {
        return packages(
                paging,
                GitLabArtifactCentralRepositoryDetailsPackagesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rpmSettings(
            final Function<GitLabArtifactCentralRpmSettingsDetailsSelector, R> selection) {
        return cursor.object(
                "rpmSettings",
                child -> selection.apply(new GitLabArtifactCentralRpmSettingsDetailsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitLabArtifactCentralRemoteSettingsSelector, R> selection) {
        return cursor.object(
                "settings", child -> selection.apply(new GitLabArtifactCentralRemoteSettingsSelectorImpl(child)));
    }

    @Override
    public BigInteger sizeBytes() {
        return cursor.requiredScalar("sizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitLabArtifactCentralRepositoryStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics",
                child -> selection.apply(new GitLabArtifactCentralRepositoryStatisticsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R updatedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("updatedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> upstreamRepositories(
            final Function<GitLabArtifactCentralUpstreamRepositoryAssociationSelector, R> selection) {
        return cursor.list(
                "upstreamRepositories",
                child -> selection.apply(new GitLabArtifactCentralUpstreamRepositoryAssociationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactCentralRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactCentralRepositoryPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final String id,
            final String artifactId,
            final Function<GitLabArtifactCentralVersionDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        requireNonNull(artifactId, PARAM_ARTIFACT_ID);
        return cursor.object(
                "version",
                child -> selection.apply(new GitLabArtifactCentralVersionDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ID_NON_NULL, id),
                Argument.of(PARAM_ARTIFACT_ID, TYPE_ID_NON_NULL, artifactId));
    }

    @Override
    public GitLabArtifactCentralRepositoryVisibility visibility() {
        return cursor.requiredScalar(
                "visibility",
                LeafType.ofEnum(
                        GitLabArtifactCentralRepositoryVisibility::of,
                        GitLabArtifactCentralRepositoryVisibility.PRIVATE));
    }
}
