package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiBuildNeedSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsSpecSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiManualVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerManagerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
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
class GitLabCiJobSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"allowFailure\":true" + ","
            + "\"artifacts\":{\"nodes\": [{\"downloadPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"browseArtifactsPath\":\"x\"" + "," + "\"canPlayJob\":true" + "," + "\"cancelable\":true" + ","
            + "\"commitPath\":\"x\"" + "," + "\"coverage\":1.5" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdByTag\":true" + "," + "\"detailedStatus\":{\"deploymentDetailsPath\": \"x\"}" + ","
            + "\"downstreamPipeline\":{\"active\": true}" + "," + "\"duration\":1" + ","
            + "\"erasedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"exitCode\":1" + ","
            + "\"expandedEnvironmentName\":\"x\"" + "," + "\"failureMessage\":\"x\"" + ","
            + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"hasOutdatedDeployment\":true" + "," + "\"id\":\"x\""
            + "," + "\"inputs\":[{\"name\": \"x\"}]" + "," + "\"inputsSpec\":[{\"default\": \"text\"}]" + ","
            + "\"jobDescription\":\"x\"" + "," + "\"kind\":\"BUILD\"" + "," + "\"manualJob\":true" + ","
            + "\"manualVariables\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + ","
            + "\"needs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pipeline\":{\"id\": \"x\"}" + "," + "\"playPath\":\"x\"" + "," + "\"playable\":true" + ","
            + "\"previousStageJobs\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"previousStageJobsOrNeeds\":{\"nodes\": [{\"__typename\": \"CiBuildNeed\", \"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"queuedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"queuedDuration\":1.5" + "," + "\"refName\":\"x\"" + "," + "\"refPath\":\"x\"" + ","
            + "\"retried\":true" + "," + "\"retryPath\":\"x\"" + "," + "\"retryable\":true" + ","
            + "\"runner\":{\"accessLevel\": \"NOT_PROTECTED\"}" + ","
            + "\"runnerManager\":{\"architectureName\": \"x\"}" + "," + "\"scheduled\":true" + ","
            + "\"scheduledAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"schedulingType\":\"x\"" + "," + "\"shortSha\":\"x\""
            + "," + "\"source\":\"x\"" + "," + "\"stage\":{\"id\": \"x\"}" + ","
            + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"CREATED\"" + "," + "\"stuck\":true" + ","
            + "\"tags\":[\"x\"]" + "," + "\"trace\":{\"htmlSummary\": \"x\"}" + "," + "\"triggered\":true" + ","
            + "\"userId\":\"x\"" + "," + "\"userPermissions\":{\"cancelBuild\": true}" + "," + "\"webPath\":\"x\""
            + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabCiJobSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.allowFailure());
        values.add(selector.artifacts(Paging.first(1), GitLabCiJobArtifactSelector::downloadPath));
        values.add(selector.browseArtifactsPath());
        values.add(selector.canPlayJob());
        values.add(selector.cancelable());
        values.add(selector.commitPath());
        values.add(selector.coverage());
        values.add(selector.createdAt());
        values.add(selector.createdByTag());
        values.add(selector.detailedStatus(GitLabDetailedStatusSelector::deploymentDetailsPath));
        values.add(selector.downstreamPipeline(GitLabPipelineSelector::active));
        values.add(selector.duration());
        values.add(selector.erasedAt());
        values.add(selector.exitCode());
        values.add(selector.expandedEnvironmentName());
        values.add(selector.failureMessage());
        values.add(selector.finishedAt());
        values.add(selector.hasOutdatedDeployment());
        values.add(selector.id());
        values.add(selector.inputs(GitLabCiInputsFieldSelector::name));
        values.add(selector.inputsSpec(GitLabCiInputsSpecSelector::defaultValue));
        values.add(selector.jobDescription());
        values.add(selector.kind());
        values.add(selector.manualJob());
        values.add(selector.manualVariables(Paging.first(1), GitLabCiManualVariableSelector::id));
        values.add(selector.name());
        values.add(selector.needs(Paging.first(1), GitLabCiBuildNeedSelector::id));
        values.add(selector.pipeline(GitLabPipelineInterfaceSelector::id));
        values.add(selector.playPath());
        values.add(selector.playable());
        values.add(selector.previousStageJobs(Paging.first(1), GitLabCiJobSelector::active));
        values.add(selector.previousStageJobsOrNeeds(
                Paging.first(1), child -> child.on(GitLabCiBuildNeedSelector.class, GitLabCiBuildNeedSelector::id)));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.queuedAt());
        values.add(selector.queuedDuration());
        values.add(selector.refName());
        values.add(selector.refPath());
        values.add(selector.retried());
        values.add(selector.retryPath());
        values.add(selector.retryable());
        values.add(selector.runner(GitLabCiRunnerSelector::accessLevel));
        values.add(selector.runnerManager(GitLabCiRunnerManagerSelector::architectureName));
        values.add(selector.scheduled());
        values.add(selector.scheduledAt());
        values.add(selector.schedulingType());
        values.add(selector.shortSha());
        values.add(selector.source());
        values.add(selector.stage(GitLabCiStageSelector::id));
        values.add(selector.startedAt());
        values.add(selector.status());
        values.add(selector.stuck());
        values.add(selector.tags());
        values.add(selector.trace(GitLabCiJobTraceSelector::htmlSummary));
        values.add(selector.triggered());
        values.add(selector.userId());
        values.add(selector.userPermissions(GitLabJobPermissionsSelector::cancelBuild));
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiJobSelectorImpl::new, GitLabCiJobSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        true,
                        true,
                        "x",
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        true,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        List.of("x"),
                        List.of(GitLabCiInputsValue.of("text")),
                        "x",
                        GitLabCiJobKind.BUILD,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1.5,
                        "x",
                        "x",
                        true,
                        "x",
                        true,
                        GitLabCiRunnerAccessLevel.NOT_PROTECTED,
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabCiJobStatus.CREATED,
                        true,
                        List.of("x"),
                        "x",
                        true,
                        "x",
                        true,
                        "x");
    }
}
