package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentUrlConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"urlConfiguration\":{\"caCert\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.urlConfiguration(GitLabClusterAgentUrlConfigurationSelector::caCert));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImpl::new,
                GitLabClusterAgentUrlConfigurationCreatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
