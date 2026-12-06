package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutEnvironmentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"deployments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"environment\":{\"applicationsCount\": 1}" + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"id\":\"x\"" + "," + "\"position\":1" + "," + "\"rollout\":{\"awaitingApproval\": true}" + ","
            + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"state\":\"PENDING\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdRolloutEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.deployments(Paging.first(1), GitLabCdDeploymentSelector::createdAt));
        values.add(selector.environment(GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.finishedAt());
        values.add(selector.id());
        values.add(selector.position());
        values.add(selector.rollout(GitLabCdRolloutSelector::awaitingApproval));
        values.add(selector.startedAt());
        values.add(selector.state());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdRolloutEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdRolloutEnvironmentSelectorImpl::new,
                GitLabCdRolloutEnvironmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCdRolloutEnvironmentState.PENDING,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
