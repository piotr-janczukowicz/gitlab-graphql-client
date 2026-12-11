package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabArtifactCentralRoleAssignmentSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R assignedRole(
            Function<GitLabArtifactCentralAssignedRoleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R assignee(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant createdAt();

    <R extends @Nullable Object> @Nullable R grantedBy(Function<GitLabUserCoreSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabArtifactCentralRole inheritedRole();

    String resourceId();

    @Nullable GitLabArtifactCentralRole role();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R userPermissions(
            Function<GitLabArtifactCentralRoleAssignmentPermissionsSelector, R> selection);
}
