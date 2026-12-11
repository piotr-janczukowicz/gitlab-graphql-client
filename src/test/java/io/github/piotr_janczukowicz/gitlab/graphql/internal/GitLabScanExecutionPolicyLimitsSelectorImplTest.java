package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanExecutionPolicyLimitsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"maxActions\":1" + "," + "\"maxActiveReached\":true" + ","
            + "\"maxAllowed\":1" + "," + "\"maxSchedules\":1" + "}";

    private static List<Object> readWithArguments(final GitLabScanExecutionPolicyLimitsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.maxActions());
        values.add(selector.maxActiveReached());
        values.add(selector.maxAllowed());
        values.add(selector.maxSchedules());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanExecutionPolicyLimitsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanExecutionPolicyLimitsSelectorImpl::new,
                GitLabScanExecutionPolicyLimitsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, true, 1, 1);
    }
}
