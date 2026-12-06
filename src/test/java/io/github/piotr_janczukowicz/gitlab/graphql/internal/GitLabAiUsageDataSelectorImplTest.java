package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataAllFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageDataCodeSuggestionEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodeSuggestionEventSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiUsageDataSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"all\":{\"nodes\": [{\"event\": \"CODE_SUGGESTIONS_REQUESTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"codeSuggestionEvents\":{\"nodes\": [{\"event\": \"CODE_SUGGESTIONS_REQUESTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAiUsageDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.all(
                Paging.first(1),
                GitLabAiUsageDataAllFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .events(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED))
                        .userIds(List.of("x"))
                        .build(),
                GitLabAiUsageEventSelector::event));
        values.add(selector.codeSuggestionEvents(
                Paging.first(1),
                GitLabAiUsageDataCodeSuggestionEventsFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .events(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED))
                        .userIds(List.of("x"))
                        .build(),
                GitLabCodeSuggestionEventSelector::event));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiUsageDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.all(Paging.first(1), GitLabAiUsageEventSelector::event));
        values.add(selector.codeSuggestionEvents(Paging.first(1), GitLabCodeSuggestionEventSelector::event));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiUsageDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiUsageDataSelectorImpl::new, GitLabAiUsageDataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null),
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiUsageDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAiUsageDataSelectorImpl::new, GitLabAiUsageDataSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null),
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null));
    }
}
