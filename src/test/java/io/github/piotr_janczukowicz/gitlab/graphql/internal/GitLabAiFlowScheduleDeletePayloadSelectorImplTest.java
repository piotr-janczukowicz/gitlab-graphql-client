package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowScheduleTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowScheduleDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiFlowSchedule\":{\"active\": true}" + ","
            + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowScheduleDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiFlowSchedule(GitLabAiFlowScheduleTypeSelector::active));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowScheduleDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowScheduleDeletePayloadSelectorImpl::new,
                GitLabAiFlowScheduleDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", List.of("x"));
    }
}
