package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyEvaluationVerdict;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernPolicyEvaluationSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"environmentId\":1" + "," + "\"evaluatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
                    + "\"mode\":\"AUDIT\"" + "," + "\"policyId\":\"x\"" + "," + "\"policyVersion\":1" + ","
                    + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"projectId\":1" + ","
                    + "\"triggerType\":\"DEPLOYMENT_REQUESTED\"" + "," + "\"userId\":1" + "," + "\"verdict\":\"ALLOW\""
                    + "," + "\"violations\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabGovernPolicyEvaluationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.environmentId());
        values.add(selector.evaluatedAt());
        values.add(selector.id());
        values.add(selector.mode());
        values.add(selector.policyId());
        values.add(selector.policyVersion());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.projectId());
        values.add(selector.triggerType());
        values.add(selector.userId());
        values.add(selector.verdict());
        values.add(selector.violations(GitLabGovernPolicyViolationSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernPolicyEvaluationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernPolicyEvaluationSelectorImpl::new,
                GitLabGovernPolicyEvaluationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        GitLabGovernPolicyEvaluationMode.AUDIT,
                        "x",
                        1,
                        1.5,
                        1,
                        GitLabGovernPolicyEvaluationTriggerType.DEPLOYMENT_REQUESTED,
                        1,
                        GitLabGovernPolicyEvaluationVerdict.ALLOW,
                        List.of(Instant.parse("2024-05-01T10:15:30Z")));
    }
}
