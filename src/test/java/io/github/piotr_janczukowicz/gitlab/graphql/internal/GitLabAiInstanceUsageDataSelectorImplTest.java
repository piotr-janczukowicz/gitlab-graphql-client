package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageDataAllFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiInstanceUsageEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiUsageEventType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiInstanceUsageDataSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"all\":{\"nodes\": [{\"event\": \"CODE_SUGGESTIONS_REQUESTED\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAiInstanceUsageDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.all(
                Paging.first(1),
                GitLabAiInstanceUsageDataAllFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .events(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED))
                        .userIds(List.of("x"))
                        .build(),
                GitLabAiInstanceUsageEventSelector::event));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabAiInstanceUsageDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.all(Paging.first(1), GitLabAiInstanceUsageEventSelector::event));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiInstanceUsageDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiInstanceUsageDataSelectorImpl::new,
                GitLabAiInstanceUsageDataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAiInstanceUsageDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiInstanceUsageDataSelectorImpl::new,
                GitLabAiInstanceUsageDataSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitLabAiUsageEventType.CODE_SUGGESTIONS_REQUESTED), false, null));
    }
}
