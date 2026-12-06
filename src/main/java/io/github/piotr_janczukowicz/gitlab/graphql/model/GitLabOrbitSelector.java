package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabOrbitSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R access(Function<GitLabOrbitAccessSelector, R> selection);

    <R extends @Nullable Object> Connection<R> excludedGroups(
            Paging paging, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(
            Paging paging, GitLabOrbitGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groups(Paging paging, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> memberGroups(
            Paging paging, GitLabOrbitMemberGroupsFilter filter, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> memberGroups(Paging paging, Function<GitLabGroupSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> List<R> queryTemplates(Function<GitLabOrbitQueryTemplateSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R schema(Function<GitLabOrbitSchemaSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R serviceStatus(Function<GitLabOrbitServiceStatusSelector, R> selection);
}
