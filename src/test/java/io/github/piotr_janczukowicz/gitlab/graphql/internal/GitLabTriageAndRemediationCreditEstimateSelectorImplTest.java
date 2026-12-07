package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationTriggerCreditEstimateSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTriageAndRemediationCreditEstimateSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"sampled\":true" + "," + "\"triggers\":[{\"credits\": 1}]" + "," + "\"windowDays\":1" + "}";

    private static List<Object> readWithArguments(final GitLabTriageAndRemediationCreditEstimateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.sampled());
        values.add(selector.triggers(GitLabTriageAndRemediationTriggerCreditEstimateSelector::credits));
        values.add(selector.windowDays());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTriageAndRemediationCreditEstimateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTriageAndRemediationCreditEstimateSelectorImpl::new,
                GitLabTriageAndRemediationCreditEstimateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of(1), 1);
    }
}
