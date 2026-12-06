package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationFlowStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTriageAndRemediationTriggerFlowStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"flowName\":\"x\"" + "," + "\"flowStatus\":\"AVAILABLE\"" + ","
            + "\"triggerType\":\"DEFAULT_BRANCH_PIPELINE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabTriageAndRemediationTriggerFlowStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.flowName());
        values.add(selector.flowStatus());
        values.add(selector.triggerType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTriageAndRemediationTriggerFlowStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTriageAndRemediationTriggerFlowStatusSelectorImpl::new,
                GitLabTriageAndRemediationTriggerFlowStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabTriageAndRemediationFlowStatus.AVAILABLE,
                        GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE);
    }
}
