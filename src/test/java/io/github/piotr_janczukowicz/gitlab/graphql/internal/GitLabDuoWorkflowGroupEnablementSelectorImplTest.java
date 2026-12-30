package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowGroupEnablementSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"enabledFoundationalFlows\":[\"x\"]" + "," + "\"foundationalFlowsEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowGroupEnablementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.enabledFoundationalFlows());
        values.add(selector.foundationalFlowsEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowGroupEnablementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowGroupEnablementSelectorImpl::new,
                GitLabDuoWorkflowGroupEnablementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), true);
    }
}
