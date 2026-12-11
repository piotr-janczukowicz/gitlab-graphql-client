package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabArtifactCentralUpstreamRepositorySummarySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabArtifactCentralRepositoryFormat format();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabArtifactCentralUpstreamRepositoryKind kind();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R settings(
            Function<GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable BigInteger sizeBytes();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R userPermissions(
            Function<GitLabArtifactCentralRepositoryPermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabArtifactCentralRepositoryVisibility visibility();
}
