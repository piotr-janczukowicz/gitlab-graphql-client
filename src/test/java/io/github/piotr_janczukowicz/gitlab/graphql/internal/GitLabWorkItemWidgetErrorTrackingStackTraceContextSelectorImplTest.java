package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImplTest {

    private static final String RESPONSE = "{" + "\"line\":\"x\"" + "," + "\"lineNumber\":1" + "}";

    private static List<Object> readWithArguments(
            final GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.line());
        values.add(selector.lineNumber());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImpl::new,
                GitLabWorkItemWidgetErrorTrackingStackTraceContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1);
    }
}
