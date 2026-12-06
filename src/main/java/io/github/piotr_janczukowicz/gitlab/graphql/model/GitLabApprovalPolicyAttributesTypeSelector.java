package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabApprovalPolicyAttributesTypeSelector {

    <R extends @Nullable Object> List<R> actionApprovers(Function<GitLabPolicyApproversTypeSelector, R> selection);

    <R extends @Nullable Object> List<R> allGroupApprovers(Function<GitLabPolicyApprovalGroupSelector, R> selection);

    <R extends @Nullable Object> List<R> customRoles(Function<GitLabMemberRoleSelector, R> selection);

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> deprecatedProperties();

    @Nullable GitLabPolicyEnforcementType enforcementType();

    List<GitLabMemberAccessLevelName> roleApprovers();

    <R extends @Nullable Object> R source(Function<GitLabSecurityPolicySourceSelector, R> selection);

    <R extends @Nullable Object> List<R> userApprovers(Function<GitLabUserCoreSelector, R> selection);
}
