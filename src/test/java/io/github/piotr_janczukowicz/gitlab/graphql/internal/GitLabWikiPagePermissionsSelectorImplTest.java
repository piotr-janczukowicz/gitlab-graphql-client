package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWikiPagePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"awardEmoji\":true" + "," + "\"createNote\":true" + ","
            + "\"markNoteAsInternal\":true" + "," + "\"readWikiPage\":true" + "}";

    private static List<Object> readWithArguments(final GitLabWikiPagePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.awardEmoji());
        values.add(selector.createNote());
        values.add(selector.markNoteAsInternal());
        values.add(selector.readWikiPage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWikiPagePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWikiPagePermissionsSelectorImpl::new,
                GitLabWikiPagePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}
