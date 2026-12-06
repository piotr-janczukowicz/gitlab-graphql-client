package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeByReportTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeBySeveritySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMttrOverTimeBucketSelectorImplTest {

    private static final String RESPONSE = "{" + "\"byReportType\":[{\"count\": 1}]" + ","
            + "\"bySeverity\":[{\"count\": 1}]" + "," + "\"count\":1" + "," + "\"endDate\":\"2024-05-01\"" + ","
            + "\"mttr\":1.5" + "," + "\"startDate\":\"2024-05-01\"" + "," + "\"sumDays\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabMttrOverTimeBucketSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.byReportType(GitLabMttrOverTimeByReportTypeSelector::count));
        values.add(selector.bySeverity(GitLabMttrOverTimeBySeveritySelector::count));
        values.add(selector.count());
        values.add(selector.endDate());
        values.add(selector.mttr());
        values.add(selector.startDate());
        values.add(selector.sumDays());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMttrOverTimeBucketSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMttrOverTimeBucketSelectorImpl::new,
                GitLabMttrOverTimeBucketSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(1), List.of(1), 1, LocalDate.of(2024, 5, 1), 1.5, LocalDate.of(2024, 5, 1), 1.5);
    }
}
