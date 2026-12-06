package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageSelector {

    <R extends @Nullable Object> R links(Function<GitLabPackageLinksSelector, R> selection);

    Instant createdAt();

    String id();

    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabPackageMetadataSelector, R> selection);

    String name();

    GitLabPackageTypeEnum packageType();

    <R extends @Nullable Object> Connection<R> pipelines(Paging paging, Function<GitLabPipelineSelector, R> selection);

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    boolean protectionRuleExists();

    GitLabPackageStatus status();

    @Nullable String statusMessage();

    <R extends @Nullable Object> Connection<R> tags(Paging paging, Function<GitLabPackageTagSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabPackagePermissionsSelector, R> selection);

    @Nullable String version();
}
