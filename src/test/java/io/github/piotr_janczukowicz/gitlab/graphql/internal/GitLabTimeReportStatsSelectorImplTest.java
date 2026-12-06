package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimeboxMetricsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimeReportStatsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"complete\":{\"count\": 1}" + "," + "\"incomplete\":{\"count\": 1}"
            + "," + "\"total\":{\"count\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabTimeReportStatsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complete(GitLabTimeboxMetricsSelector::count));
        values.add(selector.incomplete(GitLabTimeboxMetricsSelector::count));
        values.add(selector.total(GitLabTimeboxMetricsSelector::count));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTimeReportStatsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTimeReportStatsSelectorImpl::new,
                GitLabTimeReportStatsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, 1, 1);
    }
}
