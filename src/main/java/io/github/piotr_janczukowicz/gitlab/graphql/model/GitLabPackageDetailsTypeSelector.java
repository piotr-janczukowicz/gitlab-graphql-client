package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageDetailsTypeSelector {

    <R extends @Nullable Object> R links(Function<GitLabPackageLinksSelector, R> selection);

    @Nullable String composerConfigRepositoryUrl();

    @Nullable String composerUrl();

    @Nullable String conanUrl();

    Instant createdAt();

    <R extends @Nullable Object> Connection<R> dependencyLinks(
            Paging paging, Function<GitLabPackageDependencyLinkSelector, R> selection);

    String id();

    @Nullable Instant lastDownloadedAt();

    @Nullable String mavenUrl();

    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabPackageMetadataSelector, R> selection);

    String name();

    @Nullable String npmUrl();

    @Nullable String nugetUrl();

    <R extends @Nullable Object> Connection<R> packageFiles(
            Paging paging, Function<GitLabPackageFileSelector, R> selection);

    GitLabPackageTypeEnum packageType();

    <R extends @Nullable Object> Connection<R> pipelines(Paging paging, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    boolean protectionRuleExists();

    @Nullable Boolean publicPackage();

    @Nullable String pypiSetupUrl();

    @Nullable String pypiUrl();

    GitLabPackageStatus status();

    @Nullable String statusMessage();

    <R extends @Nullable Object> Connection<R> tags(Paging paging, Function<GitLabPackageTagSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabPackagePermissionsSelector, R> selection);

    @Nullable String version();

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabPackageBaseSelector, R> selection);
}
