package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationVerdict;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabGovernPolicyEvaluationSelectorImpl implements GitLabGovernPolicyEvaluationSelector {

    private final Cursor cursor;

    GitLabGovernPolicyEvaluationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer environmentId() {
        return cursor.scalar("environmentId", LeafType.INT);
    }

    @Override
    public Instant evaluatedAt() {
        return cursor.requiredScalar("evaluatedAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabGovernPolicyEvaluationMode mode() {
        return cursor.requiredScalar(
                "mode", LeafType.ofEnum(GitLabGovernPolicyEvaluationMode::of, GitLabGovernPolicyEvaluationMode.AUDIT));
    }

    @Override
    public String policyId() {
        return cursor.requiredScalar("policyId", LeafType.STRING);
    }

    @Override
    public int policyVersion() {
        return cursor.requiredScalar("policyVersion", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer projectId() {
        return cursor.scalar("projectId", LeafType.INT);
    }

    @Override
    public GitLabGovernPolicyEvaluationTriggerType triggerType() {
        return cursor.requiredScalar(
                "triggerType",
                LeafType.ofEnum(
                        GitLabGovernPolicyEvaluationTriggerType::of,
                        GitLabGovernPolicyEvaluationTriggerType.DEPLOYMENT_REQUESTED));
    }

    @Override
    public @Nullable Integer userId() {
        return cursor.scalar("userId", LeafType.INT);
    }

    @Override
    public GitLabGovernPolicyEvaluationVerdict verdict() {
        return cursor.requiredScalar(
                "verdict",
                LeafType.ofEnum(GitLabGovernPolicyEvaluationVerdict::of, GitLabGovernPolicyEvaluationVerdict.ALLOW));
    }

    @Override
    public <R extends @Nullable Object> List<R> violations(
            final Function<GitLabGovernPolicyViolationSelector, R> selection) {
        return cursor.list("violations", child -> selection.apply(new GitLabGovernPolicyViolationSelectorImpl(child)));
    }
}
