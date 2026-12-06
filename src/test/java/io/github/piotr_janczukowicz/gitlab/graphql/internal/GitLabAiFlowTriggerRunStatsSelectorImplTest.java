package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiFlowTriggerDailyRunCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowTriggerRunStatsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"dailyVolume\":[{\"date\": \"2024-05-01\"}]" + "," + "\"failedRuns\":1" + "," + "\"finishedRuns\":1"
                    + "," + "\"medianDurationSeconds\":1.5" + "," + "\"stoppedRuns\":1" + "," + "\"totalRuns\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowTriggerRunStatsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dailyVolume(GitLabAiFlowTriggerDailyRunCountSelector::date));
        values.add(selector.failedRuns());
        values.add(selector.finishedRuns());
        values.add(selector.medianDurationSeconds());
        values.add(selector.stoppedRuns());
        values.add(selector.totalRuns());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowTriggerRunStatsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowTriggerRunStatsSelectorImpl::new,
                GitLabAiFlowTriggerRunStatsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(LocalDate.of(2024, 5, 1)), 1, 1, 1.5, 1, 1);
    }
}
