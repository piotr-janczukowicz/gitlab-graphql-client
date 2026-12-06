package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesCountByDaySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"critical\":1" + "," + "\"date\":\"2024-05-01\"" + "," + "\"high\":1" + "," + "\"info\":1" + ","
                    + "\"low\":1" + "," + "\"medium\":1" + "," + "\"total\":1" + "," + "\"unknown\":1" + "}";

    private static List<Object> readWithArguments(final GitLabVulnerabilitiesCountByDaySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.critical());
        values.add(selector.date());
        values.add(selector.high());
        values.add(selector.info());
        values.add(selector.low());
        values.add(selector.medium());
        values.add(selector.total());
        values.add(selector.unknown());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabVulnerabilitiesCountByDaySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabVulnerabilitiesCountByDaySelectorImpl::new,
                GitLabVulnerabilitiesCountByDaySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, LocalDate.of(2024, 5, 1), 1, 1, 1, 1, 1, 1);
    }
}
