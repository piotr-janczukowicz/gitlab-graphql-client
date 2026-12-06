package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEscalationPolicyCreatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> @Nullable R escalationPolicy(
            Function<GitLabEscalationPolicyTypeSelector, R> selection);
}
