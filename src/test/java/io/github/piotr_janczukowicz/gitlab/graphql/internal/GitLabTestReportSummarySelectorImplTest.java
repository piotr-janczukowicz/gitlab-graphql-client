package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportTotalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestSuiteSummarySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTestReportSummarySelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"testSuites\":{\"nodes\": [{\"buildIds\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"total\":{\"count\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabTestReportSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.testSuites(Paging.first(1), GitLabTestSuiteSummarySelector::buildIds));
        values.add(selector.total(GitLabTestReportTotalSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTestReportSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTestReportSummarySelectorImpl::new,
                GitLabTestReportSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(List.of("x")), false, null), 1);
    }
}
