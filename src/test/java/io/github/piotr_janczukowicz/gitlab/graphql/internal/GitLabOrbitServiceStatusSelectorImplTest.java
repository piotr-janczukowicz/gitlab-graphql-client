package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitServiceStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"components\":[{\"name\": \"x\"}]" + "," + "\"state\":\"HEALTHY\""
            + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitServiceStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.components(GitLabOrbitServiceComponentSelector::name));
        values.add(selector.state());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitServiceStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitServiceStatusSelectorImpl::new,
                GitLabOrbitServiceStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), GitLabOrbitServiceState.HEALTHY, "x");
    }
}
