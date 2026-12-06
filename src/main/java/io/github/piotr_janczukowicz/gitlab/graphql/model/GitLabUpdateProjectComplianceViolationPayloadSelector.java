package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabUpdateProjectComplianceViolationPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R complianceViolation(
            Function<GitLabProjectComplianceViolationSelector, R> selection);

    List<String> errors();
}
