package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabWorkItemWidgetEscalationPolicySelector {

    <R extends @Nullable Object> @Nullable R escalationPolicy(
            Function<GitLabEscalationPolicyTypeSelector, R> selection);

    @Nullable GitLabWorkItemWidgetType type();
}
