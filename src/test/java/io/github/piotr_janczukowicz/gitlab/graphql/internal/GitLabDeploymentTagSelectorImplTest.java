package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentTagSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDeploymentTagSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentTagSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDeploymentTagSelectorImpl::new, GitLabDeploymentTagSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
