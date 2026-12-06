package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSentryErrorStackTraceContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSentryErrorStackTraceEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"col\":\"x\"" + "," + "\"fileName\":\"x\"" + ","
            + "\"function\":\"x\"" + "," + "\"line\":\"x\"" + "," + "\"traceContext\":[{\"code\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabSentryErrorStackTraceEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.col());
        values.add(selector.fileName());
        values.add(selector.function());
        values.add(selector.line());
        values.add(selector.traceContext(GitLabSentryErrorStackTraceContextSelector::code));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSentryErrorStackTraceEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSentryErrorStackTraceEntrySelectorImpl::new,
                GitLabSentryErrorStackTraceEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", List.of("x"));
    }
}
