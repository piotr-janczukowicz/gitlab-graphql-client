package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitQueryTemplateSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"description\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"query\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitQueryTemplateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.name());
        values.add(selector.query());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitQueryTemplateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitQueryTemplateSelectorImpl::new,
                GitLabOrbitQueryTemplateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
