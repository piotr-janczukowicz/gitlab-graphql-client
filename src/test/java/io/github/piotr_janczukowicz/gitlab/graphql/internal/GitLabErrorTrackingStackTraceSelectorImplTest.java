package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabErrorTrackingStackTraceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"absolutePath\":\"x\"" + "," + "\"columnNumber\":1" + "," + "\"context\":[{\"line\": \"x\"}]" + ","
                    + "\"filename\":\"x\"" + "," + "\"function\":\"x\"" + "," + "\"lineNumber\":1" + "}";

    private static List<Object> readWithArguments(final GitLabErrorTrackingStackTraceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.absolutePath());
        values.add(selector.columnNumber());
        values.add(selector.context(GitLabWorkItemWidgetErrorTrackingStackTraceContextSelector::line));
        values.add(selector.filename());
        values.add(selector.function());
        values.add(selector.lineNumber());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabErrorTrackingStackTraceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabErrorTrackingStackTraceSelectorImpl::new,
                GitLabErrorTrackingStackTraceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, List.of("x"), "x", "x", 1);
    }
}
