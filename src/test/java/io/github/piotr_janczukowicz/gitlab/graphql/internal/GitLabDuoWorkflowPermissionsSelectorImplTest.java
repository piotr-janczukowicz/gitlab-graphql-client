package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"deleteDuoWorkflow\":true" + "," + "\"readDuoWorkflow\":true" + ","
            + "\"restartDuoWorkflow\":true" + "," + "\"resumeDuoWorkflow\":true" + ","
            + "\"sendDuoWorkflowMessage\":true" + "," + "\"updateDuoWorkflow\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deleteDuoWorkflow());
        values.add(selector.readDuoWorkflow());
        values.add(selector.restartDuoWorkflow());
        values.add(selector.resumeDuoWorkflow());
        values.add(selector.sendDuoWorkflowMessage());
        values.add(selector.updateDuoWorkflow());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowPermissionsSelectorImpl::new,
                GitLabDuoWorkflowPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true, true, true);
    }
}
