package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNamespaceMarkdownPathsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autocompleteSourcesPath\":\"text\"" + ","
            + "\"markdownPreviewPath\":\"x\"" + "," + "\"uploadsPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectNamespaceMarkdownPathsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteSourcesPath(
                GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                        .iid("x")
                        .workItemTypeId("x")
                        .build()));
        values.add(selector.markdownPreviewPath(
                GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                        .iid("x")
                        .build()));
        values.add(selector.uploadsPath());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabProjectNamespaceMarkdownPathsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteSourcesPath());
        values.add(selector.markdownPreviewPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectNamespaceMarkdownPathsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectNamespaceMarkdownPathsSelectorImpl::new,
                GitLabProjectNamespaceMarkdownPathsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabProjectNamespaceMarkdownPathsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectNamespaceMarkdownPathsSelectorImpl::new,
                GitLabProjectNamespaceMarkdownPathsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x");
    }
}
