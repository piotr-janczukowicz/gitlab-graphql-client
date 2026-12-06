package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicBoardListsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicFiltersBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicBoardSelectorImplTest {

    private static final String RESPONSE = "{" + "\"displayColors\":true" + "," + "\"hideBacklogList\":true" + ","
            + "\"hideClosedList\":true" + "," + "\"id\":\"x\"" + ","
            + "\"labels\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"lists\":{\"nodes\": [{\"collapsed\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabEpicBoardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.displayColors());
        values.add(selector.hideBacklogList());
        values.add(selector.hideClosedList());
        values.add(selector.id());
        values.add(selector.labels(Paging.first(1), GitLabLabelSelector::archived));
        values.add(selector.lists(
                Paging.first(1),
                GitLabEpicBoardListsFilterBuilder.builder()
                        .id("x")
                        .epicFilters(GitLabEpicFiltersBuilder.builder().build())
                        .build(),
                GitLabEpicListSelector::collapsed));
        values.add(selector.name());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabEpicBoardSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lists(Paging.first(1), GitLabEpicListSelector::collapsed));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicBoardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEpicBoardSelectorImpl::new, GitLabEpicBoardSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        true,
                        "x",
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of(true), false, null),
                        "x",
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabEpicBoardSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEpicBoardSelectorImpl::new, GitLabEpicBoardSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
