package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemDecisionOptionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"content\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"recommended\":true" + "," + "\"selected\":true" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemDecisionOptionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.recommended());
        values.add(selector.selected());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemDecisionOptionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemDecisionOptionSelectorImpl::new,
                GitLabWorkItemDecisionOptionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", true, true);
    }
}
