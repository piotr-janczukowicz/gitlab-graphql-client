package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDurationStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsJobStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsPeriodCountFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineAnalyticsPeriodSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":\"1\"" + "," + "\"durationStatistics\":{\"mean\": 1.5}"
            + "," + "\"label\":\"2024-05-01\"" + "}";

    private static List<Object> readWithArguments(final GitLabPipelineAnalyticsPeriodSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count(GitLabPipelineAnalyticsPeriodCountFilterBuilder.builder()
                .status(GitLabPipelineAnalyticsJobStatus.ANY)
                .build()));
        values.add(selector.durationStatistics(GitLabCiDurationStatisticsSelector::mean));
        values.add(selector.label());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabPipelineAnalyticsPeriodSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineAnalyticsPeriodSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineAnalyticsPeriodSelectorImpl::new,
                GitLabPipelineAnalyticsPeriodSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE, 1.5, LocalDate.of(2024, 5, 1));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabPipelineAnalyticsPeriodSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineAnalyticsPeriodSelectorImpl::new,
                GitLabPipelineAnalyticsPeriodSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE);
    }
}
