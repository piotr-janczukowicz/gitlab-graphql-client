package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogBuiltInToolSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogItemVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFoundationalChatAgentFlowConfigSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFoundationalChatAgentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"flowConfig\":{\"flowConfigId\": \"x\"}" + "," + "\"id\":\"x\"" + "," + "\"itemType\":\"AGENT\"" + ","
            + "\"name\":\"x\"" + "," + "\"reference\":\"x\"" + "," + "\"referenceWithVersion\":\"x\"" + ","
            + "\"selectableInChat\":true" + "," + "\"systemPrompt\":\"x\"" + ","
            + "\"tools\":[{\"description\": \"x\"}]" + "," + "\"version\":\"x\"" + "," + "\"visibility\":\"PRIVATE\""
            + "}";

    private static List<Object> readWithArguments(final GitLabAiFoundationalChatAgentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.description());
        values.add(selector.flowConfig(GitLabAiFoundationalChatAgentFlowConfigSelector::flowConfigId));
        values.add(selector.id());
        values.add(selector.itemType());
        values.add(selector.name());
        values.add(selector.reference());
        values.add(selector.referenceWithVersion());
        values.add(selector.selectableInChat());
        values.add(selector.systemPrompt());
        values.add(selector.tools(GitLabAiCatalogBuiltInToolSelector::description));
        values.add(selector.version());
        values.add(selector.visibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFoundationalChatAgentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFoundationalChatAgentSelectorImpl::new,
                GitLabAiFoundationalChatAgentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabAiCatalogItemType.AGENT,
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        List.of("x"),
                        "x",
                        GitLabAiCatalogItemVisibility.PRIVATE);
    }
}
