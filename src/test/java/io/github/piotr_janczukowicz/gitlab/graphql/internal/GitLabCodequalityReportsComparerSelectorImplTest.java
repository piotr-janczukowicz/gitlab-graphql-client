package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportGenerationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCodequalityReportsComparerStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCodequalityReportsComparerSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"report\":{\"status\": \"SUCCESS\"}" + "," + "\"status\":\"PARSED\"" + "}";

    private static List<Object> readWithArguments(final GitLabCodequalityReportsComparerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.report(GitLabCodequalityReportsComparerReportSelector::status));
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCodequalityReportsComparerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCodequalityReportsComparerSelectorImpl::new,
                GitLabCodequalityReportsComparerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabCodequalityReportsComparerStatus.SUCCESS,
                        GitLabCodequalityReportsComparerReportGenerationStatus.PARSED);
    }
}
