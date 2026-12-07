package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernPolicyImpactUnavailableReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernPolicyImpactSelectorImplTest {

    private static final String RESPONSE = "{" + "\"complete\":true" + "," + "\"compliantCount\":1" + ","
            + "\"projectsInScopeCount\":1" + "," + "\"unavailableReason\":\"UNSUPPORTED_RULE_TYPE\"" + ","
            + "\"violatingCount\":1" + "," + "\"violatingProjects\":[{\"fullPath\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabGovernPolicyImpactSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complete());
        values.add(selector.compliantCount());
        values.add(selector.projectsInScopeCount());
        values.add(selector.unavailableReason());
        values.add(selector.violatingCount());
        values.add(selector.violatingProjects(GitLabGovernPolicyImpactProjectSelector::fullPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernPolicyImpactSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernPolicyImpactSelectorImpl::new,
                GitLabGovernPolicyImpactSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, 1, 1, GitLabGovernPolicyImpactUnavailableReason.UNSUPPORTED_RULE_TYPE, 1, List.of("x"));
    }
}
