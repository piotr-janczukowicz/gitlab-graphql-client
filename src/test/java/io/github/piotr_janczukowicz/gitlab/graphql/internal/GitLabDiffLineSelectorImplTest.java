package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDiffLineSelectorImplTest {

    private static final String RESPONSE = "{" + "\"canReceiveSuggestion\":true" + "," + "\"lineCode\":\"x\"" + ","
            + "\"newLine\":1" + "," + "\"oldLine\":1" + "," + "\"richText\":\"x\"" + "," + "\"text\":\"x\"" + ","
            + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDiffLineSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canReceiveSuggestion());
        values.add(selector.lineCode());
        values.add(selector.newLine());
        values.add(selector.oldLine());
        values.add(selector.richText());
        values.add(selector.text());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDiffLineSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDiffLineSelectorImpl::new, GitLabDiffLineSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", 1, 1, "x", "x", "x");
    }
}
