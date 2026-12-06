package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserNamespaceMarkdownPathsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"autocompleteSourcesPath\":\"text\"" + ","
            + "\"markdownPreviewPath\":\"x\"" + "," + "\"uploadsPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabUserNamespaceMarkdownPathsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteSourcesPath(
                GitLabUserNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                        .iid("x")
                        .workItemTypeId("x")
                        .build()));
        values.add(
                selector.markdownPreviewPath(GitLabUserNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                        .iid("x")
                        .build()));
        values.add(selector.uploadsPath());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabUserNamespaceMarkdownPathsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autocompleteSourcesPath());
        values.add(selector.markdownPreviewPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserNamespaceMarkdownPathsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserNamespaceMarkdownPathsSelectorImpl::new,
                GitLabUserNamespaceMarkdownPathsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabUserNamespaceMarkdownPathsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserNamespaceMarkdownPathsSelectorImpl::new,
                GitLabUserNamespaceMarkdownPathsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x");
    }
}
