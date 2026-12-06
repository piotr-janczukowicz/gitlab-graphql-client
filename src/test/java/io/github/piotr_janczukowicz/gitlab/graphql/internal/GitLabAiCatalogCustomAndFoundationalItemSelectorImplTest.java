package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiCatalogAgentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogCustomAndFoundationalItemSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"__typename\":\"AiCatalogAgent\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiCatalogCustomAndFoundationalItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitLabAiCatalogAgentSelector.class, GitLabAiCatalogAgentSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiCatalogCustomAndFoundationalItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiCatalogCustomAndFoundationalItemSelectorImpl::new,
                GitLabAiCatalogCustomAndFoundationalItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"));
    }
}
