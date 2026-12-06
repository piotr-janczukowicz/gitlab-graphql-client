package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBurnupChartDailyTotalsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxMetricsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxReportErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimeboxReportSelectorImplTest {

    private static final String RESPONSE = "{" + "\"burnupTimeSeries\":[{\"completedCount\": 1}]" + ","
            + "\"error\":{\"code\": \"UNSUPPORTED\"}" + "," + "\"stats\":{\"complete\": {\"count\": 1}}" + "}";

    private static List<Object> readWithArguments(final GitLabTimeboxReportSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.burnupTimeSeries(GitLabBurnupChartDailyTotalsSelector::completedCount));
        values.add(selector.error(GitLabTimeboxReportErrorSelector::code));
        values.add(selector.stats(child -> child.complete(GitLabTimeboxMetricsSelector::count)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimeboxReportSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTimeboxReportSelectorImpl::new, GitLabTimeboxReportSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1), GitLabTimeboxReportErrorReason.UNSUPPORTED, 1);
    }
}
