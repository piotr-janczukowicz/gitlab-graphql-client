package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTestSuiteSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"buildIds\":[\"x\"]" + "," + "\"errorCount\":1" + ","
            + "\"failedCount\":1" + "," + "\"name\":\"x\"" + "," + "\"skippedCount\":1" + "," + "\"successCount\":1"
            + "," + "\"suiteError\":\"x\"" + "," + "\"totalCount\":1" + "," + "\"totalTime\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabTestSuiteSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buildIds());
        values.add(selector.errorCount());
        values.add(selector.failedCount());
        values.add(selector.name());
        values.add(selector.skippedCount());
        values.add(selector.successCount());
        values.add(selector.suiteError());
        values.add(selector.totalCount());
        values.add(selector.totalTime());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTestSuiteSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTestSuiteSummarySelectorImpl::new,
                GitLabTestSuiteSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), 1, 1, "x", 1, 1, "x", 1, 1.5);
    }
}
