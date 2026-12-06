package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNotePermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminNote\":true" + "," + "\"awardEmoji\":true" + "," + "\"createNote\":true" + ","
                    + "\"readNote\":true" + "," + "\"repositionNote\":true" + "," + "\"resolveNote\":true" + "}";

    private static List<Object> readWithArguments(final GitLabNotePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminNote());
        values.add(selector.awardEmoji());
        values.add(selector.createNote());
        values.add(selector.readNote());
        values.add(selector.repositionNote());
        values.add(selector.resolveNote());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNotePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNotePermissionsSelectorImpl::new,
                GitLabNotePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true);
    }
}
