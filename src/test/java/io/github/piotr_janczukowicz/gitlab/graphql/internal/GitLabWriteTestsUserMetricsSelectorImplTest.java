package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWriteTestsUserMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"lastDuoActivityOn\":\"2024-05-01\"" + "," + "\"totalEventCount\":1"
            + "," + "\"writeTestsEventCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabWriteTestsUserMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastDuoActivityOn());
        values.add(selector.totalEventCount());
        values.add(selector.writeTestsEventCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWriteTestsUserMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWriteTestsUserMetricsSelectorImpl::new,
                GitLabWriteTestsUserMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), 1, 1);
    }
}
