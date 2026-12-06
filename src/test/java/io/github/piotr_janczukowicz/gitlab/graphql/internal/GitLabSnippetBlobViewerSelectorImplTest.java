package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobViewersType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSnippetBlobViewerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"collapsed\":true" + "," + "\"fileType\":\"x\"" + ","
            + "\"loadAsync\":true" + "," + "\"loadingPartialName\":\"x\"" + "," + "\"renderError\":\"x\"" + ","
            + "\"tooLarge\":true" + "," + "\"type\":\"rich\"" + "}";

    private static List<Object> readWithArguments(final GitLabSnippetBlobViewerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.collapsed());
        values.add(selector.fileType());
        values.add(selector.loadAsync());
        values.add(selector.loadingPartialName());
        values.add(selector.renderError());
        values.add(selector.tooLarge());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSnippetBlobViewerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSnippetBlobViewerSelectorImpl::new,
                GitLabSnippetBlobViewerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", true, "x", "x", true, GitLabBlobViewersType.RICH);
    }
}
