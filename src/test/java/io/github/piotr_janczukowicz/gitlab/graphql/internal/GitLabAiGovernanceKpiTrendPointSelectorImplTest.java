package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceKpiTrendPointSelectorImplTest {

    private static final String RESPONSE = "{" + "\"bucketStart\":\"2024-05-01T10:15:30Z\"" + "," + "\"count\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceKpiTrendPointSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.bucketStart());
        values.add(selector.count());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceKpiTrendPointSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceKpiTrendPointSelectorImpl::new,
                GitLabAiGovernanceKpiTrendPointSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), 1);
    }
}
