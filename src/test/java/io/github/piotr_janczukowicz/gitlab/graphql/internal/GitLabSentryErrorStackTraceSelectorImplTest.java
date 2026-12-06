package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSentryErrorStackTraceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"dateReceived\":\"x\"" + "," + "\"issueId\":\"x\"" + ","
            + "\"stackTraceEntries\":[{\"col\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabSentryErrorStackTraceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dateReceived());
        values.add(selector.issueId());
        values.add(selector.stackTraceEntries(GitLabSentryErrorStackTraceEntrySelector::col));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSentryErrorStackTraceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSentryErrorStackTraceSelectorImpl::new,
                GitLabSentryErrorStackTraceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"));
    }
}
