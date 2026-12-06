package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowTriggerDailyRunCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"date\":\"2024-05-01\"" + "," + "\"runs\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowTriggerDailyRunCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.date());
        values.add(selector.runs());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowTriggerDailyRunCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowTriggerDailyRunCountSelectorImpl::new,
                GitLabAiFlowTriggerDailyRunCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), 1);
    }
}
