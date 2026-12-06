package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowAgentPresencePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"readDuoWorkflow\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoWorkflowAgentPresencePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.readDuoWorkflow());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowAgentPresencePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowAgentPresencePermissionsSelectorImpl::new,
                GitLabDuoWorkflowAgentPresencePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}
