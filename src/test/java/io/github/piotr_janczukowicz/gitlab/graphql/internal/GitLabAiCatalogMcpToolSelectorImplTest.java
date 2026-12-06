package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogMcpToolIconSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogMcpToolSelectorImplTest {

    private static final String RESPONSE = "{" + "\"beta\":true" + "," + "\"description\":\"x\"" + ","
            + "\"icons\":[{\"mimeType\": \"x\"}]" + "," + "\"name\":\"x\"" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogMcpToolSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.beta());
        values.add(selector.description());
        values.add(selector.icons(GitLabAiCatalogMcpToolIconSelector::mimeType));
        values.add(selector.name());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogMcpToolSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogMcpToolSelectorImpl::new,
                GitLabAiCatalogMcpToolSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", List.of("x"), "x", "x");
    }
}
