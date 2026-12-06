package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSnippetPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminSnippet\":true" + "," + "\"awardEmoji\":true" + ","
            + "\"createNote\":true" + "," + "\"deleteSnippet\":true" + "," + "\"readSnippet\":true" + ","
            + "\"reportSnippet\":true" + "," + "\"updateSnippet\":true" + "}";

    private static List<Object> readWithArguments(final GitLabSnippetPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminSnippet());
        values.add(selector.awardEmoji());
        values.add(selector.createNote());
        values.add(selector.deleteSnippet());
        values.add(selector.readSnippet());
        values.add(selector.reportSnippet());
        values.add(selector.updateSnippet());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSnippetPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSnippetPermissionsSelectorImpl::new,
                GitLabSnippetPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true, true);
    }
}
