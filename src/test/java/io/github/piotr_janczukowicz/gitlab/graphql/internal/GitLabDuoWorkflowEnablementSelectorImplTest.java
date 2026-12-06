package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowEnablementCheckSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowEnablementSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"checks\":[{\"message\": \"x\"}]" + "," + "\"createDuoWorkflowForCiAllowed\":true" + ","
                    + "\"enabled\":true" + "," + "\"enabledFoundationalFlows\":[\"x\"]" + ","
                    + "\"foundationalFlowsEnabled\":true" + "," + "\"remoteFlowsEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowEnablementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checks(GitLabDuoWorkflowEnablementCheckSelector::message));
        values.add(selector.createDuoWorkflowForCiAllowed());
        values.add(selector.enabled());
        values.add(selector.enabledFoundationalFlows());
        values.add(selector.foundationalFlowsEnabled());
        values.add(selector.remoteFlowsEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowEnablementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowEnablementSelectorImpl::new,
                GitLabDuoWorkflowEnablementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), true, true, List.of("x"), true, true);
    }
}
