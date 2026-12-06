package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSentryErrorTagsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"level\":\"x\"" + "," + "\"logger\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSentryErrorTagsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.level());
        values.add(selector.logger());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSentryErrorTagsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSentryErrorTagsSelectorImpl::new,
                GitLabSentryErrorTagsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
