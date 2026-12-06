package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerAuthType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpServerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogAgentVersionSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdBy\":{\"active\": true}" + "," + "\"deprecated\":true" + "," + "\"humanVersionName\":\"x\""
            + "," + "\"id\":\"x\"" + "," + "\"item\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"mcpServers\":{\"nodes\": [{\"authType\": \"OAUTH\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"mcpTools\":[\"x\"]" + "," + "\"released\":true" + "," + "\"releasedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"systemPrompt\":\"x\"" + ","
            + "\"tools\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"userPrompt\":\"x\"" + ","
            + "\"versionName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogAgentVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.deprecated());
        values.add(selector.humanVersionName());
        values.add(selector.id());
        values.add(selector.item(GitLabAiCatalogItemSelector::createdAt));
        values.add(selector.mcpServers(Paging.first(1), GitLabAiCatalogMcpServerSelector::authType));
        values.add(selector.mcpTools());
        values.add(selector.released());
        values.add(selector.releasedAt());
        values.add(selector.systemPrompt());
        values.add(selector.tools(Paging.first(1), GitLabAiCatalogBuiltInToolSelector::description));
        values.add(selector.updatedAt());
        values.add(selector.userPrompt());
        values.add(selector.versionName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogAgentVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogAgentVersionSelectorImpl::new,
                GitLabAiCatalogAgentVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitLabAiCatalogMcpServerAuthType.OAUTH), false, null),
                        List.of("x"),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x");
    }
}
