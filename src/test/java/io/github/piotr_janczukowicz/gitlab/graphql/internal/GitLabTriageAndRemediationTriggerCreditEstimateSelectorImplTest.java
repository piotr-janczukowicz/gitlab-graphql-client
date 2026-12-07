package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTriageAndRemediationTriggerCreditEstimateSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"credits\":1" + "," + "\"runs\":1" + "," + "\"triggerType\":\"DEFAULT_BRANCH_PIPELINE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabTriageAndRemediationTriggerCreditEstimateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.credits());
        values.add(selector.runs());
        values.add(selector.triggerType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTriageAndRemediationTriggerCreditEstimateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTriageAndRemediationTriggerCreditEstimateSelectorImpl::new,
                GitLabTriageAndRemediationTriggerCreditEstimateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE);
    }
}
