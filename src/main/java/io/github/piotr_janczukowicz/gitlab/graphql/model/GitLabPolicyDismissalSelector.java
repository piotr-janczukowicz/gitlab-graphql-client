package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPolicyDismissalSelector {

    String id();

    <R extends @Nullable Object> @Nullable R securityPolicy(Function<GitLabSecurityPolicySelector, R> selection);
}
