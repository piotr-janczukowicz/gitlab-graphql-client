package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationVerdict;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyLifecycleStateFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreActionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreImpactFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStorePoliciesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStorePolicyEvaluationsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreToolCallPresetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreTriggerSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyStoreSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"actions\":[{\"id\": \"x\"}]" + "," + "\"impact\":{\"complete\": true}" + ","
                    + "\"policies\":{\"nodes\": [{\"actions\": [\"text\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + ","
                    + "\"policyEvaluations\":{\"nodes\": [{\"environmentId\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"rules\":[{\"id\": \"x\"}]" + "," + "\"toolCallPresets\":[{\"action\": \"x\"}]" + ","
                    + "\"triggers\":[{\"id\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyStoreSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actions(GitLabPolicyStoreActionSelector::id));
        values.add(selector.impact(
                GitLabPolicyStoreImpactFilterBuilder.builder().policyId("x").build(),
                GitLabGovernPolicyImpactSelector::complete));
        values.add(selector.policies(
                Paging.first(1),
                GitLabPolicyStorePoliciesFilterBuilder.builder()
                        .triggerType("x")
                        .ids(List.of("x"))
                        .lifecycleState(GitLabGovernPolicyLifecycleStateFilter.ACTIVE)
                        .build(),
                GitLabGovernPolicySelector::actions));
        values.add(selector.policyEvaluations(
                Paging.first(1),
                GitLabPolicyStorePolicyEvaluationsFilterBuilder.builder()
                        .policyId("x")
                        .mode(GitLabGovernPolicyEvaluationMode.AUDIT)
                        .verdict(GitLabGovernPolicyEvaluationVerdict.ALLOW)
                        .evaluatedAfter(Instant.parse("2024-05-01T10:15:30Z"))
                        .evaluatedBefore(Instant.parse("2024-05-01T10:15:30Z"))
                        .build(),
                GitLabGovernPolicyEvaluationSelector::environmentId));
        values.add(selector.rules(GitLabPolicyStoreRuleSelector::id));
        values.add(selector.toolCallPresets(GitLabPolicyStoreToolCallPresetSelector::action));
        values.add(selector.triggers(GitLabPolicyStoreTriggerSelector::id));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabPolicyStoreSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.impact(GitLabGovernPolicyImpactSelector::complete));
        values.add(selector.policies(Paging.first(1), GitLabGovernPolicySelector::actions));
        values.add(selector.policyEvaluations(Paging.first(1), GitLabGovernPolicyEvaluationSelector::environmentId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyStoreSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPolicyStoreSelectorImpl::new, GitLabPolicyStoreSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        true,
                        new Connection<>(List.of(List.of(GitLabJson.of("text"))), false, null),
                        new Connection<>(List.of(1), false, null),
                        List.of("x"),
                        List.of("x"),
                        List.of("x"));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabPolicyStoreSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPolicyStoreSelectorImpl::new, GitLabPolicyStoreSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        new Connection<>(List.of(List.of(GitLabJson.of("text"))), false, null),
                        new Connection<>(List.of(1), false, null));
    }
}
