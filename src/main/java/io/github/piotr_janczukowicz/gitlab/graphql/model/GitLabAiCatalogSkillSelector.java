package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogSkillSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String authorName();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String blobSha();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String commitSha();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R configurationForGroup(
            String groupId, Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R configurationForProject(
            String projectId, Function<GitLabAiCatalogItemConsumerSelector, R> selection);

    Instant createdAt();

    String description();

    @Nullable String descriptionHtml();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String directory();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R effectiveVersion(
            GitLabAiCatalogSkillEffectiveVersionFilter filter,
            Function<GitLabAiCatalogItemVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R effectiveVersion(
            Function<GitLabAiCatalogItemVersionSelector, R> selection);

    boolean foundational();

    @Nullable String foundationalFlowReference();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String gitRef();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean hasDirectProjectConfigurationsInGroup(String groupId);

    String id();

    boolean isEnabledInManagedByProject();

    GitLabAiCatalogItemType itemType();

    int last30DayUsageCount();

    <R extends @Nullable Object> @Nullable R latestVersion(
            GitLabAiCatalogSkillLatestVersionFilter filter, Function<GitLabAiCatalogItemVersionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R latestVersion(Function<GitLabAiCatalogItemVersionSelector, R> selection);

    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String path();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "19.3")
    boolean isPublic();

    @Nullable Boolean softDeleted();

    @Nullable Instant softDeletedAt();

    int starCount();

    boolean starred();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabAiCatalogItemPermissionsSelector, R> selection);

    GitLabAiCatalogItemVerificationLevel verificationLevel();

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitLabAiCatalogItemVersionSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabAiCatalogItemVisibility visibility();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String webPath();
}
