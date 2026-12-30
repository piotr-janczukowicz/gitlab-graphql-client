package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationVerdict;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyLifecycleStateFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreActionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreImpactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreImpactFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStorePoliciesFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStorePoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStorePolicyEvaluationsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStorePolicyEvaluationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreToolCallPresetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreTriggerSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyStoreSelectorImpl implements GitLabPolicyStoreSelector {

    private static final String TYPE_STRING = "String";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitLabPolicyStoreSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> actions(final Function<GitLabPolicyStoreActionSelector, R> selection) {
        return cursor.requiredList("actions", child -> selection.apply(new GitLabPolicyStoreActionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R impact(
            final GitLabPolicyStoreImpactFilter filter, final Function<GitLabGovernPolicyImpactSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "impact",
                child -> selection.apply(new GitLabGovernPolicyImpactSelectorImpl(child)),
                Argument.of("policyId", TYPE_STRING, filter.policyId()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R impact(
            final Function<GitLabGovernPolicyImpactSelector, R> selection) {
        return impact(GitLabPolicyStoreImpactFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> policies(
            final Paging paging,
            final GitLabPolicyStorePoliciesFilter filter,
            final Function<GitLabGovernPolicySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "policies",
                child -> selection.apply(new GitLabGovernPolicySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("triggerType", TYPE_STRING, filter.triggerType()),
                Argument.of("ids", "[String!]", filter.ids()),
                Argument.of(
                        "lifecycleState",
                        "GovernPolicyLifecycleStateFilter",
                        filter.lifecycleState(),
                        GitLabGovernPolicyLifecycleStateFilter::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> policies(
            final Paging paging, final Function<GitLabGovernPolicySelector, R> selection) {
        return policies(paging, GitLabPolicyStorePoliciesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> policyEvaluations(
            final Paging paging,
            final GitLabPolicyStorePolicyEvaluationsFilter filter,
            final Function<GitLabGovernPolicyEvaluationSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "policyEvaluations",
                child -> selection.apply(new GitLabGovernPolicyEvaluationSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of("policyId", TYPE_STRING, filter.policyId()),
                Argument.of(
                        "mode", "GovernPolicyEvaluationMode", filter.mode(), GitLabGovernPolicyEvaluationMode::value),
                Argument.of(
                        "verdict",
                        "GovernPolicyEvaluationVerdict",
                        filter.verdict(),
                        GitLabGovernPolicyEvaluationVerdict::value),
                Argument.of("evaluatedAfter", "Time", filter.evaluatedAfter()),
                Argument.of("evaluatedBefore", "Time", filter.evaluatedBefore()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> policyEvaluations(
            final Paging paging, final Function<GitLabGovernPolicyEvaluationSelector, R> selection) {
        return policyEvaluations(
                paging,
                GitLabPolicyStorePolicyEvaluationsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> List<R> rules(final Function<GitLabPolicyStoreRuleSelector, R> selection) {
        return cursor.requiredList("rules", child -> selection.apply(new GitLabPolicyStoreRuleSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> toolCallPresets(
            final Function<GitLabPolicyStoreToolCallPresetSelector, R> selection) {
        return cursor.requiredList(
                "toolCallPresets", child -> selection.apply(new GitLabPolicyStoreToolCallPresetSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> triggers(
            final Function<GitLabPolicyStoreTriggerSelector, R> selection) {
        return cursor.requiredList(
                "triggers", child -> selection.apply(new GitLabPolicyStoreTriggerSelectorImpl(child)));
    }
}
