package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ideName\":\"x\"" + "," + "\"language\":\"x\"" + ","
            + "\"timestamp\":\"2024-05-01\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ideName());
        values.add(selector.language());
        values.add(
                selector.timestamp(GitLabDuoCodeSuggestionsAggregationResponseDimensionsTimestampFilterBuilder.builder()
                        .granularity("x")
                        .origin(Instant.parse("2024-05-01T10:15:30Z"))
                        .build()));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.timestamp());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", LocalDate.of(2024, 5, 1), true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoCodeSuggestionsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1));
    }
}
