package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder;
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
class GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdEventAt\":\"2024-05-01\"" + "," + "\"flowType\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(
            final GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdEventAt(
                GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder.builder()
                        .granularity("x")
                        .origin(Instant.parse("2024-05-01T10:15:30Z"))
                        .build()));
        values.add(selector.flowType());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdEventAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl::new,
                GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x", 1.5, true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl::new,
                GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1));
    }
}
