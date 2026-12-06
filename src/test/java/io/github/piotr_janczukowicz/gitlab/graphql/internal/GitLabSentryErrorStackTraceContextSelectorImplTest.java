package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSentryErrorStackTraceContextSelectorImplTest {

    private static final String RESPONSE = "{" + "\"code\":\"x\"" + "," + "\"line\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSentryErrorStackTraceContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.code());
        values.add(selector.line());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSentryErrorStackTraceContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSentryErrorStackTraceContextSelectorImpl::new,
                GitLabSentryErrorStackTraceContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1);
    }
}
