package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEscalationPolicyTypeSelector {

    @Nullable String description();

    @Nullable String id();

    @Nullable String name();

    <R extends @Nullable Object> List<R> rules(Function<GitLabEscalationRuleTypeSelector, R> selection);
}
