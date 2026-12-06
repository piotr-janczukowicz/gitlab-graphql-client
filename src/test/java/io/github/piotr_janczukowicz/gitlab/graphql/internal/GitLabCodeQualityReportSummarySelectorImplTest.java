package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeQualityReportSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"blocker\":1" + "," + "\"count\":1" + "," + "\"critical\":1" + ","
            + "\"info\":1" + "," + "\"major\":1" + "," + "\"minor\":1" + "," + "\"unknown\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCodeQualityReportSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blocker());
        values.add(selector.count());
        values.add(selector.critical());
        values.add(selector.info());
        values.add(selector.major());
        values.add(selector.minor());
        values.add(selector.unknown());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeQualityReportSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeQualityReportSummarySelectorImpl::new,
                GitLabCodeQualityReportSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1, 1, 1, 1);
    }
}
