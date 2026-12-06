package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCommentTemplatePathSelectorImplTest {

    private static final String RESPONSE = "{" + "\"href\":\"x\"" + "," + "\"text\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCommentTemplatePathSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.href());
        values.add(selector.text());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCommentTemplatePathSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCommentTemplatePathSelectorImpl::new,
                GitLabCommentTemplatePathSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
