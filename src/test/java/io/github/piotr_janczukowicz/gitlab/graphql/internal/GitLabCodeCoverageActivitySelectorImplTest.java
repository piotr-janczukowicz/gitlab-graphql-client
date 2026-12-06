package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeCoverageActivitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"averageCoverage\":1.5" + "," + "\"coverageCount\":1" + ","
            + "\"date\":\"2024-05-01\"" + "," + "\"projectCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCodeCoverageActivitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.averageCoverage());
        values.add(selector.coverageCount());
        values.add(selector.date());
        values.add(selector.projectCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeCoverageActivitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeCoverageActivitySelectorImpl::new,
                GitLabCodeCoverageActivitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1, LocalDate.of(2024, 5, 1), 1);
    }
}
