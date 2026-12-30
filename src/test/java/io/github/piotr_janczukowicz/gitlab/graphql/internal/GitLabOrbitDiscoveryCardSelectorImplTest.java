package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitDiscoveryCardExperimentContextSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitDiscoveryCardSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"experimentContext\":{\"experiment\": \"x\"}" + "," + "\"show\":true" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitDiscoveryCardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.experimentContext(GitLabOrbitDiscoveryCardExperimentContextSelector::experiment));
        values.add(selector.show());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitDiscoveryCardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitDiscoveryCardSelectorImpl::new,
                GitLabOrbitDiscoveryCardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true);
    }
}
