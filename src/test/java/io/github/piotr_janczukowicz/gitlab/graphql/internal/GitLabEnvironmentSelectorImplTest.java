package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementAlertSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAutoStopSetting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabClusterAgentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsOrderByInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentDeploymentsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEnvironmentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"autoDeleteAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"autoStopAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"autoStopSetting\":\"ALWAYS\"" + ","
            + "\"clusterAgent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"deployFreezes\":[{\"cronTimezone\": \"x\"}]" + ","
            + "\"deployments\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"deploymentsDisplayCount\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + "," + "\"environmentType\":\"x\"" + "," + "\"externalUrl\":\"x\"" + ","
            + "\"fluxResourcePath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"kubernetesNamespace\":\"x\"" + ","
            + "\"lastDeployment\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"latestOpenedMostSevereAlert\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"name\":\"x\"" + ","
            + "\"path\":\"x\"" + ","
            + "\"protectedEnvironments\":{\"nodes\": [{\"name\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"slug\":\"x\"" + "," + "\"state\":\"x\"" + "," + "\"tier\":\"PRODUCTION\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"userPermissions\":{\"destroyEnvironment\": true}"
            + "}";

    private static List<Object> readWithArguments(final GitLabEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.autoDeleteAt());
        values.add(selector.autoStopAt());
        values.add(selector.autoStopSetting());
        values.add(selector.clusterAgent(GitLabClusterAgentSelector::createdAt));
        values.add(selector.createdAt());
        values.add(selector.deployFreezes(GitLabCiFreezePeriodSelector::cronTimezone));
        values.add(selector.deployments(
                Paging.first(1),
                GitLabEnvironmentDeploymentsFilterBuilder.builder()
                        .statuses(List.of(GitLabDeploymentStatus.CREATED))
                        .orderBy(GitLabDeploymentsOrderByInputBuilder.builder().build())
                        .build(),
                GitLabDeploymentSelector::createdAt));
        values.add(selector.deploymentsDisplayCount());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.environmentType());
        values.add(selector.externalUrl());
        values.add(selector.fluxResourcePath());
        values.add(selector.id());
        values.add(selector.kubernetesNamespace());
        values.add(selector.lastDeployment(GitLabDeploymentStatus.CREATED, GitLabDeploymentSelector::createdAt));
        values.add(selector.latestOpenedMostSevereAlert(GitLabAlertManagementAlertSelector::createdAt));
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.protectedEnvironments(Paging.first(1), GitLabProtectedEnvironmentSelector::name));
        values.add(selector.slug());
        values.add(selector.state());
        values.add(selector.tier());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabEnvironmentPermissionsSelector::destroyEnvironment));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deployments(Paging.first(1), GitLabDeploymentSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEnvironmentSelectorImpl::new, GitLabEnvironmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabAutoStopSetting.ALWAYS,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        GitLabDeploymentTier.PRODUCTION,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEnvironmentSelectorImpl::new, GitLabEnvironmentSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
