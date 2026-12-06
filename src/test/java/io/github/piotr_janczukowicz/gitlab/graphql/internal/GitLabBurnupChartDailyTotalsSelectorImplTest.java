package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBurnupChartDailyTotalsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"completedCount\":1" + "," + "\"completedWeight\":1" + ","
            + "\"date\":\"2024-05-01\"" + "," + "\"scopeCount\":1" + "," + "\"scopeWeight\":1" + "}";

    private static List<Object> readWithArguments(final GitLabBurnupChartDailyTotalsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.completedCount());
        values.add(selector.completedWeight());
        values.add(selector.date());
        values.add(selector.scopeCount());
        values.add(selector.scopeWeight());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBurnupChartDailyTotalsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBurnupChartDailyTotalsSelectorImpl::new,
                GitLabBurnupChartDailyTotalsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, LocalDate.of(2024, 5, 1), 1, 1);
    }
}
