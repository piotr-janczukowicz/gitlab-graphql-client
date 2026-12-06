package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAnthropicComplianceIntegrationCreatePayloadSelector {

    <R extends @Nullable Object> @Nullable R anthropicComplianceIntegration(
            Function<GitLabAnthropicComplianceIntegrationSelector, R> selection);

    @Nullable String clientMutationId();

    @Nullable GitLabAnthropicComplianceIntegrationErrorReason errorReason();

    List<String> errors();
}
