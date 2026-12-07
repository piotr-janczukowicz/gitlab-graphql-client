package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryAssignableUserSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryCurrentUserAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryImageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryManifestDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryPackageDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryPackageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRemoteSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryDetailsPackagesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryDetailsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRpmSettingsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositoryAssociationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryVersionDetailsSelector;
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

final class GitLabArtifactRegistryRepositoryDetailsSelectorImpl
        implements GitLabArtifactRegistryRepositoryDetailsSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_ID_NON_NULL = "ID!";
    private static final String PARAM_SEARCH = "search";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_ID = "id";
    private static final String PARAM_ARTIFACT_ID = "artifactId";

    private final Cursor cursor;

    GitLabArtifactRegistryRepositoryDetailsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public BigInteger artifactsCount() {
        return cursor.requiredScalar("artifactsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignableUsers(
            final String search,
            final Paging paging,
            final Function<GitLabArtifactRegistryAssignableUserSelector, R> selection) {
        requireNonNull(search, PARAM_SEARCH);
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "assignableUsers",
                child -> selection.apply(new GitLabArtifactRegistryAssignableUserSelectorImpl(child)),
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
            final Function<GitLabArtifactRegistryCurrentUserAccessSelector, R> selection) {
        return cursor.object(
                "currentUserAccess",
                child -> selection.apply(new GitLabArtifactRegistryCurrentUserAccessSelectorImpl(child)));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public BigInteger downloadsCount() {
        return cursor.requiredScalar("downloadsCount", LeafType.BIG_INTEGER);
    }

    @Override
    public GitLabArtifactRegistryRepositoryFormat format() {
        return cursor.requiredScalar(
                "format",
                LeafType.ofEnum(
                        GitLabArtifactRegistryRepositoryFormat::of, GitLabArtifactRegistryRepositoryFormat.DOCKER));
    }

    @Override
    public String id() {
        return cursor.requiredScalar(PARAM_ID, LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R image(
            final String id, final Function<GitLabArtifactRegistryImageSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "image",
                child -> selection.apply(new GitLabArtifactRegistryImageSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ID_NON_NULL, id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> images(
            final Paging paging, final Function<GitLabArtifactRegistryImageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "images",
                child -> selection.apply(new GitLabArtifactRegistryImageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public GitLabArtifactRegistryRepositoryKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(GitLabArtifactRegistryRepositoryKind::of, GitLabArtifactRegistryRepositoryKind.HOSTED));
    }

    @Override
    public @Nullable Instant lastUpdatedAt() {
        return cursor.scalar("lastUpdatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R manifest(
            final String artifactId,
            final String digest,
            final Function<GitLabArtifactRegistryManifestDetailsSelector, R> selection) {
        requireNonNull(artifactId, PARAM_ARTIFACT_ID);
        requireNonNull(digest, "digest");
        return cursor.object(
                "manifest",
                child -> selection.apply(new GitLabArtifactRegistryManifestDetailsSelectorImpl(child)),
                Argument.of(PARAM_ARTIFACT_ID, TYPE_ID_NON_NULL, artifactId),
                Argument.of("digest", "String!", digest));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageValue(
            final String id, final Function<GitLabArtifactRegistryPackageDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        return cursor.object(
                "package",
                child -> selection.apply(new GitLabArtifactRegistryPackageDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ID_NON_NULL, id));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging,
            final GitLabArtifactRegistryRepositoryDetailsPackagesFilter filter,
            final Function<GitLabArtifactRegistryPackageSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, "filter");
        return cursor.page(
                "packages",
                child -> selection.apply(new GitLabArtifactRegistryPackageSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(PARAM_SEARCH, TYPE_STRING, filter.search()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packages(
            final Paging paging, final Function<GitLabArtifactRegistryPackageSelector, R> selection) {
        return packages(
                paging,
                GitLabArtifactRegistryRepositoryDetailsPackagesFilterBuilder.builder()
                        .build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R rpmSettings(
            final Function<GitLabArtifactRegistryRpmSettingsSelector, R> selection) {
        return cursor.object(
                "rpmSettings", child -> selection.apply(new GitLabArtifactRegistryRpmSettingsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R settings(
            final Function<GitLabArtifactRegistryRemoteSettingsSelector, R> selection) {
        return cursor.object(
                "settings", child -> selection.apply(new GitLabArtifactRegistryRemoteSettingsSelectorImpl(child)));
    }

    @Override
    public BigInteger sizeBytes() {
        return cursor.requiredScalar("sizeBytes", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitLabArtifactRegistryRepositoryStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics",
                child -> selection.apply(new GitLabArtifactRegistryRepositoryStatisticsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R updatedBy(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("updatedBy", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> upstreamRepositories(
            final Function<GitLabArtifactRegistryUpstreamRepositoryAssociationSelector, R> selection) {
        return cursor.list(
                "upstreamRepositories",
                child -> selection.apply(new GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabArtifactRegistryRepositoryPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabArtifactRegistryRepositoryPermissionsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final String id,
            final String artifactId,
            final Function<GitLabArtifactRegistryVersionDetailsSelector, R> selection) {
        requireNonNull(id, PARAM_ID);
        requireNonNull(artifactId, PARAM_ARTIFACT_ID);
        return cursor.object(
                "version",
                child -> selection.apply(new GitLabArtifactRegistryVersionDetailsSelectorImpl(child)),
                Argument.of(PARAM_ID, TYPE_ID_NON_NULL, id),
                Argument.of(PARAM_ARTIFACT_ID, TYPE_ID_NON_NULL, artifactId));
    }

    @Override
    public GitLabArtifactRegistryRepositoryVisibility visibility() {
        return cursor.requiredScalar(
                "visibility",
                LeafType.ofEnum(
                        GitLabArtifactRegistryRepositoryVisibility::of,
                        GitLabArtifactRegistryRepositoryVisibility.PRIVATE));
    }
}
