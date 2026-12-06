package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathPageInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyPathSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyPathPageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"edges\":[{\"cursor\": \"x\"}]" + ","
            + "\"nodes\":[{\"isCyclic\": true}]" + "," + "\"pageInfo\":{\"endCursor\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyPathPageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.edges(GitLabDependencyPathEdgeSelector::cursor));
        values.add(selector.nodes(GitLabDependencyPathSelector::isCyclic));
        values.add(selector.pageInfo(GitLabDependencyPathPageInfoSelector::endCursor));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyPathPageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyPathPageSelectorImpl::new,
                GitLabDependencyPathPageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of(true), "x");
    }
}
