package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiDurationStatisticsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsCountFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsRateFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsJobStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobAnalyticsStatisticsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"count\":\"1\"" + "," + "\"durationStatistics\":{\"mean\": 1.5}" + "," + "\"rate\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobAnalyticsStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count(GitLabCiJobAnalyticsStatisticsCountFilterBuilder.builder()
                .status(GitLabPipelineAnalyticsJobStatus.ANY)
                .build()));
        values.add(selector.durationStatistics(GitLabCiDurationStatisticsSelector::mean));
        values.add(selector.rate(GitLabCiJobAnalyticsStatisticsRateFilterBuilder.builder()
                .status(GitLabPipelineAnalyticsJobStatus.ANY)
                .build()));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabCiJobAnalyticsStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.rate());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobAnalyticsStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobAnalyticsStatisticsSelectorImpl::new,
                GitLabCiJobAnalyticsStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE, 1.5, 1.5);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabCiJobAnalyticsStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobAnalyticsStatisticsSelectorImpl::new,
                GitLabCiJobAnalyticsStatisticsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE, 1.5);
    }
}
