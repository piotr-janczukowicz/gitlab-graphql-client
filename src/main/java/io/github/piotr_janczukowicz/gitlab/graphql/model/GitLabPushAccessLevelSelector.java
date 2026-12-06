package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPushAccessLevelSelector {

    int accessLevel();

    String accessLevelDescription();

    <R extends @Nullable Object> @Nullable R deployKey(Function<GitLabAccessLevelDeployKeySelector, R> selection);

    <R extends @Nullable Object> @Nullable R group(Function<GitLabAccessLevelGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R memberRole(Function<GitLabMemberRoleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabAccessLevelUserSelector, R> selection);
}
