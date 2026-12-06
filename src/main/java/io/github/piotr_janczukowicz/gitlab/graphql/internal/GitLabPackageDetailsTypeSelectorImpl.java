package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageBaseSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencyLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDetailsTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageFileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageLinksSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTagSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageTypeEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPackageDetailsTypeSelectorImpl implements GitLabPackageDetailsTypeSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabPackageDetailsTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R links(final Function<GitLabPackageLinksSelector, R> selection) {
        return cursor.requiredObject("_links", child -> selection.apply(new GitLabPackageLinksSelectorImpl(child)));
    }

    @Override
    public @Nullable String composerConfigRepositoryUrl() {
        return cursor.scalar("composerConfigRepositoryUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String composerUrl() {
        return cursor.scalar("composerUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String conanUrl() {
        return cursor.scalar("conanUrl", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencyLinks(
            final Paging paging, final Function<GitLabPackageDependencyLinkSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "dependencyLinks",
                child -> selection.apply(new GitLabPackageDependencyLinkSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Instant lastDownloadedAt() {
        return cursor.scalar("lastDownloadedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String mavenUrl() {
        return cursor.scalar("mavenUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R metadata(
            final Function<GitLabPackageMetadataSelector, R> selection) {
        return cursor.object("metadata", child -> selection.apply(new GitLabPackageMetadataSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String npmUrl() {
        return cursor.scalar("npmUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String nugetUrl() {
        return cursor.scalar("nugetUrl", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> packageFiles(
            final Paging paging, final Function<GitLabPackageFileSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "packageFiles",
                child -> selection.apply(new GitLabPackageFileSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public GitLabPackageTypeEnum packageType() {
        return cursor.requiredScalar(
                "packageType", LeafType.ofEnum(GitLabPackageTypeEnum::of, GitLabPackageTypeEnum.MAVEN));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> pipelines(
            final Paging paging, final Function<GitLabPipelineSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "pipelines",
                child -> selection.apply(new GitLabPipelineSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public boolean protectionRuleExists() {
        return cursor.requiredScalar("protectionRuleExists", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean publicPackage() {
        return cursor.scalar("publicPackage", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String pypiSetupUrl() {
        return cursor.scalar("pypiSetupUrl", LeafType.STRING);
    }

    @Override
    public @Nullable String pypiUrl() {
        return cursor.scalar("pypiUrl", LeafType.STRING);
    }

    @Override
    public GitLabPackageStatus status() {
        return cursor.requiredScalar("status", LeafType.ofEnum(GitLabPackageStatus::of, GitLabPackageStatus.DEFAULT));
    }

    @Override
    public @Nullable String statusMessage() {
        return cursor.scalar("statusMessage", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> tags(
            final Paging paging, final Function<GitLabPackageTagSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "tags",
                child -> selection.apply(new GitLabPackageTagSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabPackagePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions", child -> selection.apply(new GitLabPackagePermissionsSelectorImpl(child)));
    }

    @Override
    public @Nullable String version() {
        return cursor.scalar("version", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitLabPackageBaseSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "versions",
                child -> selection.apply(new GitLabPackageBaseSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
