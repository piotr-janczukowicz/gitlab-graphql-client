package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAwardEmojiRemovePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"awardEmoji\":{\"description\": \"x\"}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAwardEmojiRemovePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.awardEmoji(GitLabAwardEmojiSelector::description));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAwardEmojiRemovePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAwardEmojiRemovePayloadSelectorImpl::new,
                GitLabAwardEmojiRemovePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"));
    }
}
