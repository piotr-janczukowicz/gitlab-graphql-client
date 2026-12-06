package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNotePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemAgentPlanQuestionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"answered\":true" + "," + "\"discussionId\":\"x\"" + ","
            + "\"noteId\":\"x\"" + "," + "\"userPermissions\":{\"adminNote\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemAgentPlanQuestionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.answered());
        values.add(selector.discussionId());
        values.add(selector.noteId());
        values.add(selector.userPermissions(GitLabNotePermissionsSelector::adminNote));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemAgentPlanQuestionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemAgentPlanQuestionSelectorImpl::new,
                GitLabWorkItemAgentPlanQuestionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", true);
    }
}
