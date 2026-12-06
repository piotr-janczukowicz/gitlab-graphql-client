package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaNodeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitSchemaEdgeEndpointSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"source\":{\"description\": \"x\"}" + "," + "\"target\":{\"description\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitSchemaEdgeEndpointSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.source(GitLabOrbitSchemaNodeSelector::description));
        values.add(selector.target(GitLabOrbitSchemaNodeSelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitSchemaEdgeEndpointSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitSchemaEdgeEndpointSelectorImpl::new,
                GitLabOrbitSchemaEdgeEndpointSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
