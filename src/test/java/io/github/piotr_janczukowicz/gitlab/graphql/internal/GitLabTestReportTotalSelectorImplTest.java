package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTestReportTotalSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"error\":1" + "," + "\"failed\":1" + ","
            + "\"skipped\":1" + "," + "\"success\":1" + "," + "\"suiteError\":\"x\"" + "," + "\"time\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabTestReportTotalSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.error());
        values.add(selector.failed());
        values.add(selector.skipped());
        values.add(selector.success());
        values.add(selector.suiteError());
        values.add(selector.time());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTestReportTotalSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTestReportTotalSelectorImpl::new,
                GitLabTestReportTotalSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, "x", 1.5);
    }
}
