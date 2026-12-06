package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAnalyticsAggregationPeriod;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineAnalyticsPeriodSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPipelineAnalyticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aggregate\":{\"count\": \"1\"}" + ","
            + "\"monthPipelinesLabels\":[\"x\"]" + "," + "\"monthPipelinesSuccessful\":[1]" + ","
            + "\"monthPipelinesTotals\":[1]" + "," + "\"pipelineTimesLabels\":[\"x\"]" + ","
            + "\"pipelineTimesValues\":[1]" + "," + "\"timeSeries\":[{\"count\": \"1\"}]" + ","
            + "\"weekPipelinesLabels\":[\"x\"]" + "," + "\"weekPipelinesSuccessful\":[1]" + ","
            + "\"weekPipelinesTotals\":[1]" + "," + "\"yearPipelinesLabels\":[\"x\"]" + ","
            + "\"yearPipelinesSuccessful\":[1]" + "," + "\"yearPipelinesTotals\":[1]" + "}";

    private static List<Object> readWithArguments(final GitLabPipelineAnalyticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aggregate(GitLabPipelineAnalyticsPeriodSelector::count));
        values.add(selector.monthPipelinesLabels());
        values.add(selector.monthPipelinesSuccessful());
        values.add(selector.monthPipelinesTotals());
        values.add(selector.pipelineTimesLabels());
        values.add(selector.pipelineTimesValues());
        values.add(selector.timeSeries(
                GitLabAnalyticsAggregationPeriod.DAY, GitLabPipelineAnalyticsPeriodSelector::count));
        values.add(selector.weekPipelinesLabels());
        values.add(selector.weekPipelinesSuccessful());
        values.add(selector.weekPipelinesTotals());
        values.add(selector.yearPipelinesLabels());
        values.add(selector.yearPipelinesSuccessful());
        values.add(selector.yearPipelinesTotals());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineAnalyticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineAnalyticsSelectorImpl::new,
                GitLabPipelineAnalyticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        BigInteger.ONE,
                        List.of("x"),
                        List.of(1),
                        List.of(1),
                        List.of("x"),
                        List.of(1),
                        List.of(BigInteger.ONE),
                        List.of("x"),
                        List.of(1),
                        List.of(1),
                        List.of("x"),
                        List.of(1),
                        List.of(1));
    }
}
