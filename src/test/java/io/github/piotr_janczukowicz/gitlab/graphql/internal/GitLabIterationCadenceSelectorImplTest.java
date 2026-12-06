package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIterationCadenceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"active\":true" + "," + "\"automatic\":true" + "," + "\"description\":\"x\"" + ","
                    + "\"durationInWeeks\":1" + "," + "\"id\":\"x\"" + "," + "\"iterationsInAdvance\":1" + ","
                    + "\"rollOver\":true" + "," + "\"startDate\":\"2024-05-01\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabIterationCadenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.automatic());
        values.add(selector.description());
        values.add(selector.durationInWeeks());
        values.add(selector.id());
        values.add(selector.iterationsInAdvance());
        values.add(selector.rollOver());
        values.add(selector.startDate());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIterationCadenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIterationCadenceSelectorImpl::new,
                GitLabIterationCadenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, "x", 1, "x", 1, true, LocalDate.of(2024, 5, 1), "x");
    }
}
