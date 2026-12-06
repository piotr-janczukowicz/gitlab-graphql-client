package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodeSuggestionMetricsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"acceptedCount\":1" + "," + "\"acceptedLinesOfCode\":1" + ","
            + "\"contributorsCount\":1" + "," + "\"ideNames\":[\"x\"]" + "," + "\"languages\":[\"x\"]" + ","
            + "\"shownCount\":1" + "," + "\"shownLinesOfCode\":1" + "}";

    private static List<Object> readWithArguments(final GitLabCodeSuggestionMetricsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.acceptedCount());
        values.add(selector.acceptedLinesOfCode());
        values.add(selector.contributorsCount());
        values.add(selector.ideNames());
        values.add(selector.languages());
        values.add(selector.shownCount());
        values.add(selector.shownLinesOfCode());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodeSuggestionMetricsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodeSuggestionMetricsSelectorImpl::new,
                GitLabCodeSuggestionMetricsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, List.of("x"), List.of("x"), 1, 1);
    }
}
