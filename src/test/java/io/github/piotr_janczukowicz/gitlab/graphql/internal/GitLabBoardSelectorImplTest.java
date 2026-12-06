package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardEpicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardIssueInputBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBoardListsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationCadenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIterationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMilestoneSelector;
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
class GitLabBoardSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"assignee\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"epics\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"hideBacklogList\":true" + "," + "\"hideClosedList\":true" + "," + "\"id\":\"x\"" + ","
                    + "\"iteration\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
                    + "\"iterationCadence\":{\"active\": true}" + ","
                    + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + ","
                    + "\"lists\":{\"nodes\": [{\"collapsed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
                    + "," + "\"milestone\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"name\":\"x\"" + ","
                    + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\""
                    + "," + "\"weight\":1" + "}";

    private static List<Object> readWithArguments(final GitLabBoardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assignee(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.epics(
                Paging.first(1),
                GitLabBoardEpicsFilterBuilder.builder()
                        .issueFilters(GitLabBoardIssueInputBuilder.builder().build())
                        .sort(GitLabEpicSort.START_DATE_DESC)
                        .build(),
                GitLabBoardEpicSelector::blocked));
        values.add(selector.hideBacklogList());
        values.add(selector.hideClosedList());
        values.add(selector.id());
        values.add(selector.iteration(GitLabIterationSelector::createdAt));
        values.add(selector.iterationCadence(GitLabIterationCadenceSelector::active));
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.lists(
                Paging.first(1),
                GitLabBoardListsFilterBuilder.builder()
                        .id("x")
                        .issueFilters(GitLabBoardIssueInputBuilder.builder().build())
                        .build(),
                GitLabBoardListSelector::collapsed));
        values.add(selector.milestone(GitLabMilestoneSelector::createdAt));
        values.add(selector.name());
        values.add(selector.updatedAt());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.weight());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabBoardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.epics(Paging.first(1), GitLabBoardEpicSelector::blocked));
        values.add(selector.lists(Paging.first(1), GitLabBoardListSelector::collapsed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBoardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBoardSelectorImpl::new, GitLabBoardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(true), false, null),
                        true,
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabBoardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBoardSelectorImpl::new, GitLabBoardSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(true), false, null), new Connection<>(List.of(true), false, null));
    }
}
