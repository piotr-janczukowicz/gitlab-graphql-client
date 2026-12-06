package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicDescendantCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"closedEpics\":1" + "," + "\"closedIssues\":1" + ","
            + "\"openedEpics\":1" + "," + "\"openedIssues\":1" + "}";

    private static List<Object> readWithArguments(final GitLabEpicDescendantCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.closedEpics());
        values.add(selector.closedIssues());
        values.add(selector.openedEpics());
        values.add(selector.openedIssues());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicDescendantCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabEpicDescendantCountSelectorImpl::new,
                GitLabEpicDescendantCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1, 1);
    }
}
