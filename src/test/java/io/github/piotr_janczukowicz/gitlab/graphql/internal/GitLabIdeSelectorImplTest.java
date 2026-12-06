package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIdeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"codeSuggestionsEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabIdeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.codeSuggestionsEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIdeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabIdeSelectorImpl::new, GitLabIdeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
