package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSnippetBlobViewerSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSnippetBlobSelectorImplTest {

    private static final String RESPONSE = "{" + "\"binary\":true" + "," + "\"externalStorage\":\"x\"" + ","
            + "\"mode\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"plainData\":\"x\"" + ","
            + "\"rawPath\":\"x\"" + "," + "\"rawPlainData\":\"x\"" + "," + "\"renderedAsText\":true" + ","
            + "\"richData\":\"x\"" + "," + "\"richViewer\":{\"collapsed\": true}" + ","
            + "\"simpleViewer\":{\"collapsed\": true}" + "," + "\"size\":1" + "}";

    private static List<Object> readWithArguments(final GitLabSnippetBlobSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.binary());
        values.add(selector.externalStorage());
        values.add(selector.mode());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.plainData());
        values.add(selector.rawPath());
        values.add(selector.rawPlainData());
        values.add(selector.renderedAsText());
        values.add(selector.richData());
        values.add(selector.richViewer(GitLabSnippetBlobViewerSelector::collapsed));
        values.add(selector.simpleViewer(GitLabSnippetBlobViewerSelector::collapsed));
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSnippetBlobSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSnippetBlobSelectorImpl::new, GitLabSnippetBlobSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x", "x", "x", "x", "x", true, "x", true, true, 1);
    }
}
