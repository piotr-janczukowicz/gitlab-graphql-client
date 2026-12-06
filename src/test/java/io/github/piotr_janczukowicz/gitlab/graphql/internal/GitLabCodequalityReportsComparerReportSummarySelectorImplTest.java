package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodequalityReportsComparerReportSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"errored\":1" + "," + "\"resolved\":1" + "," + "\"total\":1" + "}";

    private static List<Object> readWithArguments(
            final GitLabCodequalityReportsComparerReportSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errored());
        values.add(selector.resolved());
        values.add(selector.total());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodequalityReportsComparerReportSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodequalityReportsComparerReportSummarySelectorImpl::new,
                GitLabCodequalityReportsComparerReportSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1);
    }
}
