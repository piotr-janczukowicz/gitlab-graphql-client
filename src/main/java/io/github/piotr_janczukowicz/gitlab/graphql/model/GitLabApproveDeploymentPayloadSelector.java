package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabApproveDeploymentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R deploymentApproval(
            Function<GitLabDeploymentApprovalSelector, R> selection);

    List<String> errors();
}
