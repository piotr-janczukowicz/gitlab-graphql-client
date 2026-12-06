package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileRunMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationFlowStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTriageAndRemediationCapabilitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"enabled\":true" + "," + "\"flowStatus\":\"AVAILABLE\"" + ","
            + "\"runMode\":\"MANUAL\"" + "," + "\"triggerType\":\"DEFAULT_BRANCH_PIPELINE\"" + "}";

    private static List<Object> readWithArguments(final GitLabTriageAndRemediationCapabilitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enabled());
        values.add(selector.flowStatus());
        values.add(selector.runMode());
        values.add(selector.triggerType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTriageAndRemediationCapabilitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTriageAndRemediationCapabilitySelectorImpl::new,
                GitLabTriageAndRemediationCapabilitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabTriageAndRemediationFlowStatus.AVAILABLE,
                        GitLabSecurityScanProfileRunMode.MANUAL,
                        GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE);
    }
}
