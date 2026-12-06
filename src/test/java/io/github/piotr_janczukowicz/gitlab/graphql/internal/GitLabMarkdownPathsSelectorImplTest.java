package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMarkdownPathsSelectorImplTest {

    private static final String TEXT = "text";

    private static final String RESPONSE =
            "{" + "\"autocompleteSourcesPath\":\"text\"" + "," + "\"markdownPreviewPath\":\"x\"" + ","
                    + "\"uploadsPath\":\"x\"" + "," + "\"__typename\":\"GroupNamespaceMarkdownPaths\"" + "}";

    private static List<Object> readWithArguments(final GitLabMarkdownPathsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteSourcesPath(GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .iid("x")
                .workItemTypeId("x")
                .build()));
        values.add(selector.markdownPreviewPath(GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                .iid("x")
                .build()));
        values.add(selector.uploadsPath());
        values.add(selector.on(
                GitLabGroupNamespaceMarkdownPathsSelector.class,
                GitLabGroupNamespaceMarkdownPathsSelector::autocompleteSourcesPath));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabMarkdownPathsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteSourcesPath());
        values.add(selector.markdownPreviewPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMarkdownPathsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMarkdownPathsSelectorImpl::new, GitLabMarkdownPathsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of(TEXT), "x", "x", GitLabJson.of(TEXT));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabMarkdownPathsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMarkdownPathsSelectorImpl::new,
                GitLabMarkdownPathsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of(TEXT), "x");
    }
}
