package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoCodeSuggestionsAggregationResponseSelectorImplTest {

    private static final String RESPONSE = "{" + "\"acceptanceRate\":1.5" + "," + "\"acceptedCount\":1" + ","
            + "\"dimensions\":{\"ideName\": \"x\"}" + "," + "\"rejectedCount\":1" + "," + "\"shownCount\":1" + ","
            + "\"suggestionSizeSum\":1" + "," + "\"totalCount\":1" + "," + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.acceptanceRate());
        values.add(selector.acceptedCount());
        values.add(selector.dimensions(GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelector::ideName));
        values.add(selector.rejectedCount());
        values.add(selector.shownCount());
        values.add(selector.suggestionSizeSum(
                GitLabDuoCodeSuggestionsAggregationResponseSuggestionSizeSumFilterBuilder.builder()
                        .status(List.of("x"))
                        .build()));
        values.add(selector.totalCount());
        values.add(selector.usersCount());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.suggestionSizeSum());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl::new,
                GitLabDuoCodeSuggestionsAggregationResponseSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1, "x", 1, 1, 1, 1, 1);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoCodeSuggestionsAggregationResponseSelectorImpl::new,
                GitLabDuoCodeSuggestionsAggregationResponseSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(1);
    }
}
