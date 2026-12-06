package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPolicyScopeSelector {

    <R extends @Nullable Object> Connection<R> complianceFrameworks(
            Paging paging, Function<GitLabComplianceFrameworkSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> excludingApplicationAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    boolean excludingArchivedProjects();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> excludingBusinessImpactAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> excludingBusinessUnitAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> excludingExposureAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> excludingGroups(
            Paging paging, Function<GitLabGroupSelector, R> selection);

    boolean excludingPersonalProjects();

    <R extends @Nullable Object> Connection<R> excludingProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> includingApplicationAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> includingBusinessImpactAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> includingBusinessUnitAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> includingExposureAttributes(
            Paging paging, Function<GitLabSecurityAttributeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> includingGroups(
            Paging paging, Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> includingProjects(
            Paging paging, Function<GitLabProjectSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabPolicyScopeMatchMode matchMode();
}
