package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationMethod;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerCreationState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagersFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerProjectsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRunnerPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiRunnerSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"accessLevel\":\"NOT_PROTECTED\"" + "," + "\"active\":true" + ","
            + "\"adminUrl\":\"x\"" + "," + "\"contactedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdBy\":{\"active\": true}" + ","
            + "\"creationMethod\":\"REGISTRATION_TOKEN\"" + "," + "\"creationState\":\"STARTED\"" + ","
            + "\"description\":\"x\"" + "," + "\"editAdminUrl\":\"x\"" + "," + "\"ephemeralAuthenticationToken\":\"x\""
            + "," + "\"ephemeralRegisterUrl\":\"x\"" + ","
            + "\"groups\":{\"nodes\": [{\"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"jobCount\":1" + "," + "\"jobExecutionStatus\":\"IDLE\"" + ","
            + "\"jobs\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"locked\":true" + "," + "\"maintenanceNote\":\"x\"" + "," + "\"maintenanceNoteHtml\":\"x\"" + ","
            + "\"managers\":{\"nodes\": [{\"architectureName\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"maximumTimeout\":1" + "," + "\"ownerProject\":{\"avatarUrl\": \"x\"}" + "," + "\"paused\":true"
            + "," + "\"privateProjectsMinutesCostFactor\":1.5" + "," + "\"projectCount\":1" + ","
            + "\"projects\":{\"nodes\": [{\"actualRepositorySizeLimit\": 1.5}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"publicProjectsMinutesCostFactor\":1.5" + "," + "\"registerAdminUrl\":\"x\"" + ","
            + "\"runUntagged\":true" + "," + "\"runnerType\":\"INSTANCE_TYPE\"" + "," + "\"shortSha\":\"x\"" + ","
            + "\"status\":\"ONLINE\"" + "," + "\"tagList\":[\"x\"]" + ","
            + "\"tokenExpiresAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"tokenRotationDeadline\":\"2024-05-01T10:15:30Z\""
            + "," + "\"upgradeStatus\":\"INVALID\"" + "," + "\"userPermissions\":{\"assignRunner\": true}" + ","
            + "\"uuid\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel());
        values.add(selector.active());
        values.add(selector.adminUrl());
        values.add(selector.contactedAt());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.creationMethod());
        values.add(selector.creationState());
        values.add(selector.description());
        values.add(selector.editAdminUrl());
        values.add(selector.ephemeralAuthenticationToken());
        values.add(selector.ephemeralRegisterUrl());
        values.add(selector.groups(Paging.first(1), GitLabGroupInterfaceSelector::avatarUrl));
        values.add(selector.id());
        values.add(selector.jobCount(GitLabCiRunnerJobCountFilterBuilder.builder()
                .statuses(List.of(GitLabCiJobStatus.CREATED))
                .build()));
        values.add(selector.jobExecutionStatus());
        values.add(selector.jobs(
                Paging.first(1),
                GitLabCiRunnerJobsFilterBuilder.builder()
                        .statuses(List.of(GitLabCiJobStatus.CREATED))
                        .build(),
                GitLabCiJobInterfaceSelector::active));
        values.add(selector.locked());
        values.add(selector.maintenanceNote());
        values.add(selector.maintenanceNoteHtml());
        values.add(selector.managers(
                Paging.first(1),
                GitLabCiRunnerManagersFilterBuilder.builder()
                        .systemId("x")
                        .status(GitLabCiRunnerStatus.ONLINE)
                        .build(),
                GitLabCiRunnerManagerSelector::architectureName));
        values.add(selector.maximumTimeout());
        values.add(selector.ownerProject(GitLabProjectInterfaceSelector::avatarUrl));
        values.add(selector.paused());
        values.add(selector.privateProjectsMinutesCostFactor());
        values.add(selector.projectCount());
        values.add(selector.projects(
                Paging.first(1),
                GitLabCiRunnerProjectsFilterBuilder.builder()
                        .membership(true)
                        .search("x")
                        .searchNamespaces(true)
                        .topics(List.of("x"))
                        .personal(true)
                        .sort("x")
                        .namespacePath("x")
                        .build(),
                GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.publicProjectsMinutesCostFactor());
        values.add(selector.registerAdminUrl());
        values.add(selector.runUntagged());
        values.add(selector.runnerType());
        values.add(selector.shortSha());
        values.add(selector.status());
        values.add(selector.tagList());
        values.add(selector.tokenExpiresAt());
        values.add(selector.tokenRotationDeadline());
        values.add(selector.upgradeStatus());
        values.add(selector.userPermissions(GitLabRunnerPermissionsSelector::assignRunner));
        values.add(selector.uuid());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiRunnerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.jobCount());
        values.add(selector.jobs(Paging.first(1), GitLabCiJobInterfaceSelector::active));
        values.add(selector.managers(Paging.first(1), GitLabCiRunnerManagerSelector::architectureName));
        values.add(selector.projects(Paging.first(1), GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiRunnerSelectorImpl::new, GitLabCiRunnerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabCiRunnerAccessLevel.NOT_PROTECTED,
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        GitLabCiRunnerCreationMethod.REGISTRATION_TOKEN,
                        GitLabCiRunnerCreationState.STARTED,
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1,
                        GitLabCiRunnerJobExecutionStatus.IDLE,
                        new Connection<>(List.of(true), false, null),
                        true,
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        1,
                        "x",
                        true,
                        1.5,
                        1,
                        new Connection<>(List.of(1.5), false, null),
                        1.5,
                        "x",
                        true,
                        GitLabCiRunnerType.INSTANCE_TYPE,
                        "x",
                        GitLabCiRunnerStatus.ONLINE,
                        List.of("x"),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCiRunnerUpgradeStatus.INVALID,
                        true,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiRunnerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiRunnerSelectorImpl::new, GitLabCiRunnerSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(1.5), false, null));
    }
}
