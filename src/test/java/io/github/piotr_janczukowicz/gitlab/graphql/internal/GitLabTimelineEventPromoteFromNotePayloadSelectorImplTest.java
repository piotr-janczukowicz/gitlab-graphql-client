package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimelineEventTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimelineEventPromoteFromNotePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"timelineEvent\":{\"action\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabTimelineEventPromoteFromNotePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.timelineEvent(GitLabTimelineEventTypeSelector::action));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimelineEventPromoteFromNotePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimelineEventPromoteFromNotePayloadSelectorImpl::new,
                GitLabTimelineEventPromoteFromNotePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), "x");
    }
}
