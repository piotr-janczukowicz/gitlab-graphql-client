package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabMemberRoleSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> R baseAccessLevel(Function<GitLabAccessLevelSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> List<R> dependentSecurityPolicies(Function<GitLabApprovalPolicySelector, R> selection);

    @Nullable String description();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String detailsPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String editPath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> Connection<R> enabledPermissions(
            Paging paging, Function<GitLabCustomizableStandardPermissionSelector, R> selection);

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer membersCount();

    @Nullable String name();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Integer usersCount();
}
