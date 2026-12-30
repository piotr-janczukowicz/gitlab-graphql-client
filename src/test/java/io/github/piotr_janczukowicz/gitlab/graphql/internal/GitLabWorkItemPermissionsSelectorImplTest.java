package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabWorkItemPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminParentLink\":true" + "," + "\"adminWorkItem\":true" + ","
            + "\"adminWorkItemLink\":true" + "," + "\"blockedWorkItems\":true" + "," + "\"cloneWorkItem\":true" + ","
            + "\"createNote\":true" + "," + "\"createWorkItemDecision\":true" + "," + "\"deleteWorkItem\":true" + ","
            + "\"generateWorkItemAgentPlan\":true" + "," + "\"markNoteAsInternal\":true" + "," + "\"moveWorkItem\":true"
            + "," + "\"readWorkItem\":true" + "," + "\"reportSpam\":true" + "," + "\"setWorkItemMetadata\":true" + ","
            + "\"summarizeComments\":true" + "," + "\"updateWorkItem\":true" + "," + "\"updateWorkItemHierarchy\":true"
            + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminParentLink());
        values.add(selector.adminWorkItem());
        values.add(selector.adminWorkItemLink());
        values.add(selector.blockedWorkItems());
        values.add(selector.cloneWorkItem());
        values.add(selector.createNote());
        values.add(selector.createWorkItemDecision());
        values.add(selector.deleteWorkItem());
        values.add(selector.generateWorkItemAgentPlan());
        values.add(selector.markNoteAsInternal());
        values.add(selector.moveWorkItem());
        values.add(selector.readWorkItem());
        values.add(selector.reportSpam());
        values.add(selector.setWorkItemMetadata());
        values.add(selector.summarizeComments());
        values.add(selector.updateWorkItem());
        values.add(selector.updateWorkItemHierarchy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemPermissionsSelectorImpl::new,
                GitLabWorkItemPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true);
    }
}
