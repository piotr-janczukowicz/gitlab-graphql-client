package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyPathPageInfoSelectorImplTest {

    private static final String RESPONSE = "{" + "\"endCursor\":\"x\"" + "," + "\"hasNextPage\":true" + ","
            + "\"hasPreviousPage\":true" + "," + "\"startCursor\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyPathPageInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.endCursor());
        values.add(selector.hasNextPage());
        values.add(selector.hasPreviousPage());
        values.add(selector.startCursor());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyPathPageInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyPathPageInfoSelectorImpl::new,
                GitLabDependencyPathPageInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, true, "x");
    }
}
