package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsFieldSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSchedulePermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineScheduleVariableSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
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
class GitLabPipelineScheduleSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"cron\":\"x\"" + "," + "\"cronTimezone\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"editPath\":\"x\"" + "," + "\"forTag\":true" + "," + "\"id\":\"x\"" + ","
            + "\"inputs\":{\"nodes\": [{\"name\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"lastPipeline\":{\"active\": true}" + "," + "\"nextRunAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"owner\":{\"active\": true}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"realNextRun\":\"2024-05-01T10:15:30Z\"" + "," + "\"ref\":\"x\"" + "," + "\"refForDisplay\":\"x\"" + ","
            + "\"refPath\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"adminPipelineSchedule\": true}" + ","
            + "\"variables\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabPipelineScheduleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.createdAt());
        values.add(selector.cron());
        values.add(selector.cronTimezone());
        values.add(selector.description());
        values.add(selector.editPath());
        values.add(selector.forTag());
        values.add(selector.id());
        values.add(selector.inputs(Paging.first(1), GitLabCiInputsFieldSelector::name));
        values.add(selector.lastPipeline(GitLabPipelineSelector::active));
        values.add(selector.nextRunAt());
        values.add(selector.owner(GitLabUserCoreSelector::active));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.realNextRun());
        values.add(selector.ref());
        values.add(selector.refForDisplay());
        values.add(selector.refPath());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabPipelineSchedulePermissionsSelector::adminPipelineSchedule));
        values.add(selector.variables(Paging.first(1), GitLabPipelineScheduleVariableSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineScheduleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineScheduleSelectorImpl::new,
                GitLabPipelineScheduleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        new Connection<>(List.of("x"), false, null));
    }
}
