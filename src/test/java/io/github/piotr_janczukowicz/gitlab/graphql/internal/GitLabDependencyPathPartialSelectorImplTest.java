package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyPathPartialSelectorImplTest {

    private static final String RESPONSE = "{" + "\"name\":\"x\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyPathPartialSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyPathPartialSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyPathPartialSelectorImpl::new,
                GitLabDependencyPathPartialSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
