package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeCoverageSummarySelectorImplTest {

    private static final String RESPONSE = "{" + "\"averageCoverage\":1.5" + "," + "\"coverageCount\":1" + ","
            + "\"lastUpdatedOn\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(final GitLabCodeCoverageSummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.averageCoverage());
        values.add(selector.coverageCount());
        values.add(selector.lastUpdatedOn());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeCoverageSummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeCoverageSummarySelectorImpl::new,
                GitLabCodeCoverageSummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1, LocalDate.of(2024, 5, 1));
    }
}
