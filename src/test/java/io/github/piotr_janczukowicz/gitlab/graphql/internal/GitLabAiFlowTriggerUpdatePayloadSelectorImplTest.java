package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerErrorReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowTriggerUpdatePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"aiFlowTrigger\":{\"active\": true}" + "," + "\"clientMutationId\":\"x\"" + ","
                    + "\"errorReason\":\"INSUFFICIENT_SERVICE_ACCOUNT_ACCESS\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowTriggerUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiFlowTrigger(GitLabAiFlowTriggerTypeSelector::active));
        values.add(selector.clientMutationId());
        values.add(selector.errorReason());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowTriggerUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowTriggerUpdatePayloadSelectorImpl::new,
                GitLabAiFlowTriggerUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, "x", GitLabAiFlowTriggerErrorReason.INSUFFICIENT_SERVICE_ACCOUNT_ACCESS, List.of("x"));
    }
}
