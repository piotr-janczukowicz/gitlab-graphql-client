package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentApplicationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentDriverBindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceEnvironmentHealthSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdEnvironmentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"applications\":{\"nodes\": [{\"servicesCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"applicationsCount\":1" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + ","
            + "\"environmentDriverBindings\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"healthStatus\":\"UNKNOWN\"" + "," + "\"id\":\"x\"" + ","
            + "\"latestFinishedRolloutEnvironment\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"name\":\"x\""
            + "," + "\"organization\":{\"avatarUrl\": \"x\"}" + ","
            + "\"rolloutEnvironments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"serviceEnvironmentHealths\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"servicesCount\":1" + "," + "\"tier\":\"DEVELOPMENT\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabCdEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.applications(Paging.first(1), GitLabCdEnvironmentApplicationSelector::servicesCount));
        values.add(selector.applicationsCount());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.environmentDriverBindings(
                Paging.first(1), GitLabCdEnvironmentDriverBindingSelector::createdAt));
        values.add(selector.healthStatus());
        values.add(selector.id());
        values.add(selector.latestFinishedRolloutEnvironment(GitLabCdRolloutEnvironmentSelector::createdAt));
        values.add(selector.name());
        values.add(selector.organization(GitLabOrganizationSelector::avatarUrl));
        values.add(selector.rolloutEnvironments(Paging.first(1), GitLabCdRolloutEnvironmentSelector::createdAt));
        values.add(selector.serviceEnvironmentHealths(
                Paging.first(1), GitLabCdServiceEnvironmentHealthSelector::createdAt));
        values.add(selector.servicesCount());
        values.add(selector.tier());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdEnvironmentSelectorImpl::new, GitLabCdEnvironmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(1), false, null),
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabCdServiceHealth.UNKNOWN,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        1,
                        GitLabCdEnvironmentTier.DEVELOPMENT,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
