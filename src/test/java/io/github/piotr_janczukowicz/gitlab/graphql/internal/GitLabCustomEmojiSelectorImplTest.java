package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomEmojiPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomEmojiSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"external\":true"
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"url\":\"x\"" + ","
            + "\"userPermissions\":{\"createCustomEmoji\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabCustomEmojiSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.external());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.url());
        values.add(selector.userPermissions(GitLabCustomEmojiPermissionsSelector::createCustomEmoji));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomEmojiSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCustomEmojiSelectorImpl::new, GitLabCustomEmojiSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), true, "x", "x", "x", true);
    }
}
