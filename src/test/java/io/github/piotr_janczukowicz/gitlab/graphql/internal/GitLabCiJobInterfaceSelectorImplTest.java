package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobArtifactSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiStageSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDetailedStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJobPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectInterfaceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobInterfaceSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"allowFailure\":true" + ","
            + "\"artifacts\":{\"nodes\": [{\"downloadPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"browseArtifactsPath\":\"x\"" + "," + "\"canPlayJob\":true" + "," + "\"cancelable\":true" + ","
            + "\"commitPath\":\"x\"" + "," + "\"coverage\":1.5" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdByTag\":true" + "," + "\"detailedStatus\":{\"deploymentDetailsPath\": \"x\"}" + ","
            + "\"duration\":1" + "," + "\"erasedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"exitCode\":1" + ","
            + "\"failureMessage\":\"x\"" + "," + "\"finishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"kind\":\"BUILD\"" + "," + "\"manualJob\":true" + "," + "\"name\":\"x\"" + ","
            + "\"pipeline\":{\"id\": \"x\"}" + "," + "\"playPath\":\"x\"" + "," + "\"playable\":true" + ","
            + "\"project\":{\"avatarUrl\": \"x\"}" + "," + "\"queuedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"queuedDuration\":1.5" + "," + "\"refName\":\"x\"" + "," + "\"refPath\":\"x\"" + ","
            + "\"retried\":true" + "," + "\"retryPath\":\"x\"" + "," + "\"retryable\":true" + ","
            + "\"runner\":{\"accessLevel\": \"NOT_PROTECTED\"}" + "," + "\"scheduled\":true" + ","
            + "\"scheduledAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"schedulingType\":\"x\"" + "," + "\"shortSha\":\"x\""
            + "," + "\"source\":\"x\"" + "," + "\"stage\":{\"id\": \"x\"}" + ","
            + "\"startedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"CREATED\"" + "," + "\"stuck\":true" + ","
            + "\"tags\":[\"x\"]" + "," + "\"trace\":{\"htmlSummary\": \"x\"}" + "," + "\"triggered\":true" + ","
            + "\"userPermissions\":{\"cancelBuild\": true}" + "," + "\"webPath\":\"x\"" + ","
            + "\"__typename\":\"CiJob\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobInterfaceSelectorImpl selector) {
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
        values.add(selector.duration());
        values.add(selector.erasedAt());
        values.add(selector.exitCode());
        values.add(selector.failureMessage());
        values.add(selector.finishedAt());
        values.add(selector.id());
        values.add(selector.kind());
        values.add(selector.manualJob());
        values.add(selector.name());
        values.add(selector.pipeline(GitLabPipelineInterfaceSelector::id));
        values.add(selector.playPath());
        values.add(selector.playable());
        values.add(selector.project(GitLabProjectInterfaceSelector::avatarUrl));
        values.add(selector.queuedAt());
        values.add(selector.queuedDuration());
        values.add(selector.refName());
        values.add(selector.refPath());
        values.add(selector.retried());
        values.add(selector.retryPath());
        values.add(selector.retryable());
        values.add(selector.runner(GitLabCiRunnerSelector::accessLevel));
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
        values.add(selector.userPermissions(GitLabJobPermissionsSelector::cancelBuild));
        values.add(selector.webPath());
        values.add(selector.on(GitLabCiJobSelector.class, GitLabCiJobSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobInterfaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobInterfaceSelectorImpl::new,
                GitLabCiJobInterfaceSelectorImplTest::readWithArguments);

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
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        GitLabCiJobKind.BUILD,
                        true,
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1.5,
                        "x",
                        "x",
                        true,
                        "x",
                        true,
                        GitLabCiRunnerAccessLevel.NOT_PROTECTED,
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
                        true,
                        "x",
                        true);
    }
}
