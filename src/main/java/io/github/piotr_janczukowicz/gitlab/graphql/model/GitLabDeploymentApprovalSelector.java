package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDeploymentApprovalSelector {

    @Nullable String comment();

    @Nullable Instant createdAt();

    @Nullable GitLabDeploymentsApprovalStatus status();

    @Nullable Instant updatedAt();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
