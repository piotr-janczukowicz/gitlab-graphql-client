package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabScanExecutionPolicyCommitPayloadSelector {

    @Nullable String branch();

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> List<R> validationErrors(
            Function<GitLabSecurityPolicyValidationErrorSelector, R> selection);
}
