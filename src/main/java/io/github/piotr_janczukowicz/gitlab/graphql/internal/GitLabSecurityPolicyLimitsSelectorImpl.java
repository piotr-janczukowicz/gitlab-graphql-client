package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicyLimitsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyLimitsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeLimitsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityPolicyLimitsSelectorImpl implements GitLabSecurityPolicyLimitsSelector {

    private final Cursor cursor;

    GitLabSecurityPolicyLimitsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R approval(
            final Function<GitLabSecurityPolicyTypeLimitsSelector, R> selection) {
        return cursor.requiredObject(
                "approval", child -> selection.apply(new GitLabSecurityPolicyTypeLimitsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R pipelineExecution(
            final Function<GitLabSecurityPolicyTypeLimitsSelector, R> selection) {
        return cursor.requiredObject(
                "pipelineExecution", child -> selection.apply(new GitLabSecurityPolicyTypeLimitsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R scanExecution(
            final Function<GitLabScanExecutionPolicyLimitsSelector, R> selection) {
        return cursor.requiredObject(
                "scanExecution", child -> selection.apply(new GitLabScanExecutionPolicyLimitsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R vulnerabilityManagement(
            final Function<GitLabSecurityPolicyTypeLimitsSelector, R> selection) {
        return cursor.requiredObject(
                "vulnerabilityManagement",
                child -> selection.apply(new GitLabSecurityPolicyTypeLimitsSelectorImpl(child)));
    }
}
