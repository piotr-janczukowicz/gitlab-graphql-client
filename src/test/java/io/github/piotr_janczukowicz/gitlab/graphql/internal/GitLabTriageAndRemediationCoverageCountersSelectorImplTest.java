package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTriageAndRemediationCoverageCountersSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autoCount\":1" + "," + "\"enabledCount\":1" + ","
            + "\"flowMissingCount\":1" + "," + "\"needsAttentionCount\":1" + "," + "\"notEnabledCount\":1" + "}";

    private static List<Object> readWithArguments(
            final GitLabTriageAndRemediationCoverageCountersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autoCount());
        values.add(selector.enabledCount());
        values.add(selector.flowMissingCount());
        values.add(selector.needsAttentionCount());
        values.add(selector.notEnabledCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTriageAndRemediationCoverageCountersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTriageAndRemediationCoverageCountersSelectorImpl::new,
                GitLabTriageAndRemediationCoverageCountersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1);
    }
}
