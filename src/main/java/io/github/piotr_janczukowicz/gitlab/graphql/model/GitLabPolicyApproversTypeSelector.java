package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPolicyApproversTypeSelector {

    <R extends @Nullable Object> List<R> allGroups(Function<GitLabPolicyApprovalGroupSelector, R> selection);

    <R extends @Nullable Object> List<R> customRoles(Function<GitLabMemberRoleSelector, R> selection);

    List<GitLabMemberAccessLevelName> roles();

    <R extends @Nullable Object> List<R> users(Function<GitLabUserCoreSelector, R> selection);
}
