package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSuggestionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"applied\":true" + "," + "\"fromContent\":\"x\"" + ","
            + "\"fromLine\":1" + "," + "\"id\":\"x\"" + "," + "\"toContent\":\"x\"" + "," + "\"toLine\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSuggestionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.applied());
        values.add(selector.fromContent());
        values.add(selector.fromLine());
        values.add(selector.id());
        values.add(selector.toContent());
        values.add(selector.toLine());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSuggestionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSuggestionSelectorImpl::new, GitLabSuggestionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", 1, "x", "x", 1);
    }
}
