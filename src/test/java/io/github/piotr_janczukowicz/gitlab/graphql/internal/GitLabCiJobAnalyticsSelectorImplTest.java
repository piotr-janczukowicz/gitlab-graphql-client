package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobAnalyticsStatisticsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobAnalyticsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"name\":\"x\"" + "," + "\"stageName\":\"x\"" + "," + "\"statistics\":{\"count\": \"1\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobAnalyticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        values.add(selector.stageName());
        values.add(selector.statistics(GitLabCiJobAnalyticsStatisticsSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobAnalyticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobAnalyticsSelectorImpl::new,
                GitLabCiJobAnalyticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", BigInteger.ONE);
    }
}
