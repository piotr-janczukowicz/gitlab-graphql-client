package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserContributionDaySelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"date\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserContributionDaySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.date());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserContributionDaySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserContributionDaySelectorImpl::new,
                GitLabUserContributionDaySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, LocalDate.of(2024, 5, 1));
    }
}
