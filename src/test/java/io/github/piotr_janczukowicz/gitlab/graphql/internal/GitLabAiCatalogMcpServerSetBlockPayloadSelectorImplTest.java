package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogMcpServerSetBlockPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"mcpServer\":{\"authType\": \"OAUTH\"}" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogMcpServerSetBlockPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.mcpServer(GitLabAiCatalogMcpServerSelector::authType));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogMcpServerSetBlockPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogMcpServerSetBlockPayloadSelectorImpl::new,
                GitLabAiCatalogMcpServerSetBlockPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), GitLabAiCatalogMcpServerAuthType.OAUTH);
    }
}
