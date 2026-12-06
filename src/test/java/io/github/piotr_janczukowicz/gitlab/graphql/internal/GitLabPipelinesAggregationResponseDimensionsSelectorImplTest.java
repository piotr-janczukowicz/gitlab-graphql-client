package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelinesAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"finishedAt\":\"2024-05-01\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
                    + "\"ref\":\"x\"" + "," + "\"source\":\"x\"" + "," + "\"startedAt\":\"2024-05-01\"" + ","
                    + "\"status\":\"x\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabPipelinesAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.finishedAt(GitLabPipelinesAggregationResponseDimensionsFinishedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.ref());
        values.add(selector.source());
        values.add(selector.startedAt(GitLabPipelinesAggregationResponseDimensionsStartedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.status());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabPipelinesAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.finishedAt());
        values.add(selector.startedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelinesAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelinesAggregationResponseDimensionsSelectorImpl::new,
                GitLabPipelinesAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(LocalDate.of(2024, 5, 1), 1.5, "x", "x", LocalDate.of(2024, 5, 1), "x", true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabPipelinesAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelinesAggregationResponseDimensionsSelectorImpl::new,
                GitLabPipelinesAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), LocalDate.of(2024, 5, 1));
    }
}
