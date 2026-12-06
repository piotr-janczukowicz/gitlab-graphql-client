package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceClusterAgentMappingSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"namespaceClusterAgentMapping\":{\"clusterAgentId\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.namespaceClusterAgentMapping(GitLabNamespaceClusterAgentMappingSelector::clusterAgentId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingPayloadSelectorImpl selector =
                SelectorReads.readMapped(
                        RESPONSE,
                        GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingPayloadSelectorImpl::new,
                        GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingPayloadSelectorImplTest
                                ::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
