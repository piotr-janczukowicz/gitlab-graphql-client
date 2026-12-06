package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAwardEmojiSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetAwardEmojiSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"awardEmoji\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"downvotes\":1" + "," + "\"newCustomEmojiPath\":\"x\"" + "," + "\"type\":\"AGENT_PLAN\"" + ","
            + "\"upvotes\":1" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemWidgetAwardEmojiSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.awardEmoji(Paging.first(1), GitLabAwardEmojiSelector::description));
        values.add(selector.downvotes());
        values.add(selector.newCustomEmojiPath());
        values.add(selector.type());
        values.add(selector.upvotes());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemWidgetAwardEmojiSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemWidgetAwardEmojiSelectorImpl::new,
                GitLabWorkItemWidgetAwardEmojiSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null), 1, "x", GitLabWorkItemWidgetType.AGENT_PLAN, 1);
    }
}
