package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAgentConfigurationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAgentConfigurationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentConfigurationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentConfigurationSelectorImpl::new,
                GitLabAgentConfigurationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
