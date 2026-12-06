package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabValueStreamMetricLinkTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabValueStreamAnalyticsDateMetricSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"date\":\"2024-05-01\"" + "," + "\"identifier\":\"x\"" + "," + "\"links\":[{\"docsLink\": true}]"
                    + "," + "\"title\":\"x\"" + "," + "\"unit\":\"x\"" + "," + "\"value\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabValueStreamAnalyticsDateMetricSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.date());
        values.add(selector.identifier());
        values.add(selector.links(GitLabValueStreamMetricLinkTypeSelector::docsLink));
        values.add(selector.title());
        values.add(selector.unit());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabValueStreamAnalyticsDateMetricSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabValueStreamAnalyticsDateMetricSelectorImpl::new,
                GitLabValueStreamAnalyticsDateMetricSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x", List.of(true), "x", "x", 1.5);
    }
}
