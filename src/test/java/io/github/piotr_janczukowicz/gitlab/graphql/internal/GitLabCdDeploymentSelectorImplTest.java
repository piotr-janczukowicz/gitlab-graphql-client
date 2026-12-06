package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentTransitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdDeploymentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"deploymentTransitions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"rolloutEnvironment\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"service\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"startedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"state\":\"PENDING\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdDeploymentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.deploymentTransitions(Paging.first(1), GitLabCdDeploymentTransitionSelector::createdAt));
        values.add(selector.finishedAt());
        values.add(selector.id());
        values.add(selector.rolloutEnvironment(GitLabCdRolloutEnvironmentSelector::createdAt));
        values.add(selector.service(GitLabCdServiceSelector::createdAt));
        values.add(selector.startedAt());
        values.add(selector.state());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdDeploymentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdDeploymentSelectorImpl::new, GitLabCdDeploymentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCdDeploymentState.PENDING,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
