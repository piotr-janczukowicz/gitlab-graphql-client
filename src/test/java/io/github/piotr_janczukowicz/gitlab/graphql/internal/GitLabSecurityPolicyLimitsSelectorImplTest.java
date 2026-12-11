package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanExecutionPolicyLimitsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicyTypeLimitsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityPolicyLimitsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"approval\":{\"maxActiveReached\": true}" + ","
            + "\"pipelineExecution\":{\"maxActiveReached\": true}" + "," + "\"scanExecution\":{\"maxActions\": 1}" + ","
            + "\"vulnerabilityManagement\":{\"maxActiveReached\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityPolicyLimitsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approval(GitLabSecurityPolicyTypeLimitsSelector::maxActiveReached));
        values.add(selector.pipelineExecution(GitLabSecurityPolicyTypeLimitsSelector::maxActiveReached));
        values.add(selector.scanExecution(GitLabScanExecutionPolicyLimitsSelector::maxActions));
        values.add(selector.vulnerabilityManagement(GitLabSecurityPolicyTypeLimitsSelector::maxActiveReached));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityPolicyLimitsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityPolicyLimitsSelectorImpl::new,
                GitLabSecurityPolicyLimitsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, 1, true);
    }
}
