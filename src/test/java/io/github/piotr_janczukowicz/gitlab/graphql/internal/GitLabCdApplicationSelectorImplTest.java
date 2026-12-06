package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationFlowDefinitionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationRolloutsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationServicesFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdApplicationVersionSetsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdRolloutStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceHealth;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdServiceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCdVersionSetStatus;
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
class GitLabCdApplicationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{"
            + "\"applicationFlowDefinitions\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"deployments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + ","
            + "\"environments\":{\"nodes\": [{\"applicationsCount\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"health\":\"UNKNOWN\"" + "," + "\"id\":\"x\"" + ","
            + "\"lastDeployedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"links\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"organization\":{\"avatarUrl\": \"x\"}" + ","
            + "\"rollouts\":{\"nodes\": [{\"awaitingApproval\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"services\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"status\":\"HEALTHY\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"createCdApplicationFlowDefinition\": true}" + ","
            + "\"versionSets\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabCdApplicationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.applicationFlowDefinitions(
                Paging.first(1), GitLabCdApplicationFlowDefinitionSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.deployments(Paging.first(1), GitLabCdDeploymentSelector::createdAt));
        values.add(selector.description());
        values.add(selector.environments(Paging.first(1), GitLabCdEnvironmentSelector::applicationsCount));
        values.add(selector.health());
        values.add(selector.id());
        values.add(selector.lastDeployedAt());
        values.add(selector.links(Paging.first(1), GitLabCdApplicationLinkSelector::createdAt));
        values.add(selector.name());
        values.add(selector.organization(GitLabOrganizationSelector::avatarUrl));
        values.add(selector.rollouts(
                Paging.first(1),
                GitLabCdApplicationRolloutsFilterBuilder.builder()
                        .statuses(List.of(GitLabCdRolloutStatus.ACTIVE))
                        .search("x")
                        .build(),
                GitLabCdRolloutSelector::awaitingApproval));
        values.add(selector.services(
                Paging.first(1),
                GitLabCdApplicationServicesFilterBuilder.builder().search("x").build(),
                GitLabCdServiceSelector::createdAt));
        values.add(selector.status());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabCdApplicationPermissionsSelector::createCdApplicationFlowDefinition));
        values.add(selector.versionSets(
                Paging.first(1),
                GitLabCdApplicationVersionSetsFilterBuilder.builder()
                        .search("x")
                        .statuses(List.of(GitLabCdVersionSetStatus.DEPLOYING))
                        .build(),
                GitLabCdVersionSetSelector::createdAt));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCdApplicationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.rollouts(Paging.first(1), GitLabCdRolloutSelector::awaitingApproval));
        values.add(selector.services(Paging.first(1), GitLabCdServiceSelector::createdAt));
        values.add(selector.versionSets(Paging.first(1), GitLabCdVersionSetSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCdApplicationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCdApplicationSelectorImpl::new, GitLabCdApplicationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        new Connection<>(List.of(1), false, null),
                        GitLabCdServiceHealth.UNKNOWN,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        GitLabCdApplicationStatus.HEALTHY,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCdApplicationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCdApplicationSelectorImpl::new,
                GitLabCdApplicationSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
