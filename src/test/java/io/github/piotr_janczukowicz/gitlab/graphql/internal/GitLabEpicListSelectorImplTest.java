package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicFiltersBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListEpicsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicListMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEpicSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLabelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicListSelectorImplTest {

    private static final String RESPONSE = "{" + "\"collapsed\":true" + ","
            + "\"epics\":{\"nodes\": [{\"blocked\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"label\":{\"archived\": true}" + "," + "\"listType\":\"x\"" + ","
            + "\"metadata\":{\"epicsCount\": 1}" + "," + "\"position\":1" + "," + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabEpicListSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.collapsed());
        values.add(selector.epics(
                Paging.first(1),
                GitLabEpicListEpicsFilterBuilder.builder()
                        .filters(GitLabEpicFiltersBuilder.builder().build())
                        .build(),
                GitLabEpicSelector::blocked));
        values.add(selector.id());
        values.add(selector.label(GitLabLabelSelector::archived));
        values.add(selector.listType());
        values.add(selector.metadata(GitLabEpicListMetadataSelector::epicsCount));
        values.add(selector.position());
        values.add(selector.title());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabEpicListSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.epics(Paging.first(1), GitLabEpicSelector::blocked));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabEpicListSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEpicListSelectorImpl::new, GitLabEpicListSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, new Connection<>(List.of(true), false, null), "x", true, "x", 1, 1, "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabEpicListSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabEpicListSelectorImpl::new, GitLabEpicListSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of(true), false, null));
    }
}
