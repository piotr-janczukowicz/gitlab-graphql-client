package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutGateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutTransitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"application\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"applicationFlowDefinition\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"awaitingApproval\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"gates\":[{\"id\": \"x\"}]" + "," + "\"id\":\"x\""
            + "," + "\"iid\":1" + ","
            + "\"rolloutEnvironments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"rolloutSteps\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + ","
            + "\"rolloutTransitions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"PENDING\"" + ","
            + "\"triggeredByUser\":{\"active\": true}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"versionSet\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"workflowRef\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdRolloutSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.application(GitLabCdApplicationSelector::createdAt));
        values.add(selector.applicationFlowDefinition(GitLabCdApplicationFlowDefinitionSelector::createdAt));
        values.add(selector.awaitingApproval());
        values.add(selector.createdAt());
        values.add(selector.finishedAt());
        values.add(selector.gates(GitLabCdRolloutGateSelector::id));
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.rolloutEnvironments(Paging.first(1), GitLabCdRolloutEnvironmentSelector::createdAt));
        values.add(selector.rolloutSteps(GitLabCdRolloutStepSelector::createdAt));
        values.add(selector.rolloutTransitions(Paging.first(1), GitLabCdRolloutTransitionSelector::createdAt));
        values.add(selector.startedAt());
        values.add(selector.state());
        values.add(selector.triggeredByUser(GitLabUserCoreSelector::active));
        values.add(selector.updatedAt());
        values.add(selector.versionSet(GitLabCdVersionSetSelector::createdAt));
        values.add(selector.workflowRef());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdRolloutSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdRolloutSelectorImpl::new, GitLabCdRolloutSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        "x",
                        1,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCdRolloutState.PENDING,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
