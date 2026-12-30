package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceHtmlSummaryFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobTraceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"htmlSummary\":\"x\"" + "," + "\"size\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobTraceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.htmlSummary(
                GitLabCiJobTraceHtmlSummaryFilterBuilder.builder().lastLines(1).build()));
        values.add(selector.size());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiJobTraceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.htmlSummary());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTraceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiJobTraceSelectorImpl::new, GitLabCiJobTraceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", BigInteger.ONE);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiJobTraceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiJobTraceSelectorImpl::new, GitLabCiJobTraceSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
