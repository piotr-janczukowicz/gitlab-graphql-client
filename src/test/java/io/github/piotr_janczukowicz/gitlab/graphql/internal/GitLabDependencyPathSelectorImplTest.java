package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPartialSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyPathSelectorImplTest {

    private static final String RESPONSE = "{" + "\"isCyclic\":true" + "," + "\"path\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyPathSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.isCyclic());
        values.add(selector.path(GitLabDependencyPathPartialSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyPathSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyPathSelectorImpl::new,
                GitLabDependencyPathSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of("x"));
    }
}
