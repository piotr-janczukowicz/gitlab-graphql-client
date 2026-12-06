package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiTemplateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"content\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiTemplateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.content());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiTemplateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiTemplateSelectorImpl::new, GitLabCiTemplateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
