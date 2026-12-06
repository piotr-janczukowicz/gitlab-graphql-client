package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeploymentsAggregationResponseDimensionsSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01\"" + ","
            + "\"environment\":{\"autoDeleteAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"finishedAt\":\"2024-05-01\""
            + "," + "\"ref\":\"x\"" + "," + "\"status\":\"x\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabDeploymentsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt(GitLabDeploymentsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                .build()));
        values.add(selector.environment(GitLabEnvironmentSelector::autoDeleteAt));
        values.add(selector.finishedAt(GitLabDeploymentsAggregationResponseDimensionsFinishedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                .build()));
        values.add(selector.ref());
        values.add(selector.status());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDeploymentsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.finishedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeploymentsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDeploymentsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        LocalDate.of(2024, 5, 1),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        LocalDate.of(2024, 5, 1),
                        "x",
                        "x",
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDeploymentsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeploymentsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDeploymentsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), LocalDate.of(2024, 5, 1));
    }
}
