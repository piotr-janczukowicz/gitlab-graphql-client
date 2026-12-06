package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceKpiTrendPointSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceKpiSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"count\":1" + "," + "\"cumulativeTrend\":[{\"bucketStart\": \"2024-05-01T10:15:30Z\"}]" + ","
                    + "\"previousCount\":1" + "," + "\"trend\":[{\"bucketStart\": \"2024-05-01T10:15:30Z\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceKpiSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.cumulativeTrend(GitLabAiGovernanceKpiTrendPointSelector::bucketStart));
        values.add(selector.previousCount());
        values.add(selector.trend(GitLabAiGovernanceKpiTrendPointSelector::bucketStart));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceKpiSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceKpiSelectorImpl::new,
                GitLabAiGovernanceKpiSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        List.of(Instant.parse("2024-05-01T10:15:30Z")),
                        1,
                        List.of(Instant.parse("2024-05-01T10:15:30Z")));
    }
}
