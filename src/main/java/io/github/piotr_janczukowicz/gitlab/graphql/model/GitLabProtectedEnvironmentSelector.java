package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabProtectedEnvironmentSelector {

    <R extends @Nullable Object> Connection<R> approvalRules(
            Paging paging, Function<GitLabProtectedEnvironmentApprovalRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployAccessLevels(
            Paging paging, Function<GitLabProtectedEnvironmentDeployAccessLevelSelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabGroupSelector, R> selection);

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    @Nullable Integer requiredApprovalCount();
}
