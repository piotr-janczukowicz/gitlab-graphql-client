package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDeploymentTier;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricBucketingInterval;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDoraMetricsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDoraSelectorImplTest {

    private static final String RESPONSE = "{" + "\"metrics\":[{\"changeFailureRate\": 1.5}]" + "}";

    private static List<Object> readWithArguments(final GitLabDoraSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metrics(
                GitLabDoraMetricsFilterBuilder.builder()
                        .startDate(LocalDate.of(2024, 5, 1))
                        .endDate(LocalDate.of(2024, 5, 1))
                        .interval(GitLabDoraMetricBucketingInterval.ALL)
                        .environmentTiers(List.of(GitLabDeploymentTier.PRODUCTION))
                        .build(),
                GitLabDoraMetricSelector::changeFailureRate));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDoraSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metrics(GitLabDoraMetricSelector::changeFailureRate));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDoraSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDoraSelectorImpl::new, GitLabDoraSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(1.5));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDoraSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDoraSelectorImpl::new, GitLabDoraSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(List.of(1.5));
    }
}
