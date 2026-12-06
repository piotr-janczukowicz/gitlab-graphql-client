package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportDegradationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportSummarySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodequalityReportsComparerReportSelectorImplTest {

    private static final String RESPONSE = "{" + "\"existingErrors\":[{\"description\": \"x\"}]" + ","
            + "\"newErrors\":[{\"description\": \"x\"}]" + "," + "\"resolvedErrors\":[{\"description\": \"x\"}]" + ","
            + "\"status\":\"SUCCESS\"" + "," + "\"summary\":{\"errored\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabCodequalityReportsComparerReportSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.existingErrors(GitLabCodequalityReportsComparerReportDegradationSelector::description));
        values.add(selector.newErrors(GitLabCodequalityReportsComparerReportDegradationSelector::description));
        values.add(selector.resolvedErrors(GitLabCodequalityReportsComparerReportDegradationSelector::description));
        values.add(selector.status());
        values.add(selector.summary(GitLabCodequalityReportsComparerReportSummarySelector::errored));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodequalityReportsComparerReportSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodequalityReportsComparerReportSelectorImpl::new,
                GitLabCodequalityReportsComparerReportSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"), List.of("x"), List.of("x"), GitLabCodequalityReportsComparerStatus.SUCCESS, 1);
    }
}
