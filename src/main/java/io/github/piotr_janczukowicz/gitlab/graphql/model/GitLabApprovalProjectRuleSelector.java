package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabApprovalProjectRuleSelector {

    @Nullable Integer approvalsRequired();

    @Nullable Double coverageMinimumThreshold();

    <R extends @Nullable Object> Connection<R> eligibleApprovers(
            Paging paging, Function<GitLabUserCoreSelector, R> selection);

    String id();

    @Nullable String name();

    @Nullable GitLabApprovalRuleType type();
}
