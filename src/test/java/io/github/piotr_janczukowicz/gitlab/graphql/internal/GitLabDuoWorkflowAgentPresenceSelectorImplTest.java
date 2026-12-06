package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresencePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowSourceType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowTriggerSource;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowAgentPresenceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"agentCatalogWebPath\":\"x\"" + "," + "\"agentName\":\"x\"" + ","
            + "\"flowTrigger\":{\"active\": true}" + "," + "\"sessionId\":\"x\"" + "," + "\"sessionWebPath\":\"x\""
            + "," + "\"sourceLink\":\"x\"" + "," + "\"sourceType\":\"SLACK\"" + "," + "\"triggerSource\":\"HUMAN\""
            + "," + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"readDuoWorkflow\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowAgentPresenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentCatalogWebPath());
        values.add(selector.agentName());
        values.add(selector.flowTrigger(GitLabAiFlowTriggerTypeSelector::active));
        values.add(selector.sessionId());
        values.add(selector.sessionWebPath());
        values.add(selector.sourceLink());
        values.add(selector.sourceType());
        values.add(selector.triggerSource());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabDuoWorkflowAgentPresencePermissionsSelector::readDuoWorkflow));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowAgentPresenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowAgentPresenceSelectorImpl::new,
                GitLabDuoWorkflowAgentPresenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        "x",
                        GitLabDuoWorkflowSourceType.SLACK,
                        GitLabDuoWorkflowTriggerSource.HUMAN,
                        true,
                        true);
    }
}
