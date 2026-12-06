package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContributionsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabContributionsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt(GitLabContributionsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabContributionsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContributionsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContributionsAggregationResponseDimensionsSelectorImpl::new,
                GitLabContributionsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, LocalDate.of(2024, 5, 1));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabContributionsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContributionsAggregationResponseDimensionsSelectorImpl::new,
                GitLabContributionsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1));
    }
}
