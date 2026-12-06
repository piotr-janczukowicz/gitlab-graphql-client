package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWorkItemSavedViewTypeSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable String description();

    @Nullable GitLabJson displaySettings();

    <R extends @Nullable Object> List<R> filterWarnings(
            Function<GitLabWorkItemSavedViewFilterWarningTypeSelector, R> selection);

    @Nullable GitLabJson filters();

    String id();

    boolean isPrivate();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R lastUpdatedBy(Function<GitLabUserCoreSelector, R> selection);

    String name();

    String namespaceId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "18.10")
    boolean privateValue();

    String shareUrl();

    @Nullable GitLabWorkItemSort sort();

    boolean subscribed();

    Instant updatedAt();

    <R extends @Nullable Object> R userPermissions(Function<GitLabSavedViewPermissionsSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> workItems(Paging paging, Function<GitLabWorkItemSelector, R> selection);
}
