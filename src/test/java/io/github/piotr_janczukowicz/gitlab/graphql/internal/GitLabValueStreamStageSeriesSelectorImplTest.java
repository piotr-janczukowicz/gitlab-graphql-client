package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamAnalyticsDateMetricSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamStageSeriesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"averageDurations\":[{\"date\": \"2024-05-01\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamStageSeriesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.averageDurations(GitLabValueStreamAnalyticsDateMetricSelector::date));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamStageSeriesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamStageSeriesSelectorImpl::new,
                GitLabValueStreamStageSeriesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(LocalDate.of(2024, 5, 1)));
    }
}
