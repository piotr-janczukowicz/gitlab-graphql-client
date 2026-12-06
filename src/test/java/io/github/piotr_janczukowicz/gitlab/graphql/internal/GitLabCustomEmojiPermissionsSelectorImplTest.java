package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomEmojiPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createCustomEmoji\":true" + "," + "\"deleteCustomEmoji\":true" + ","
            + "\"readCustomEmoji\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCustomEmojiPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createCustomEmoji());
        values.add(selector.deleteCustomEmoji());
        values.add(selector.readCustomEmoji());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomEmojiPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomEmojiPermissionsSelectorImpl::new,
                GitLabCustomEmojiPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true);
    }
}
