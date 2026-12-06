package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabFindingReportsComparerStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabFindingReportsComparerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"report\":{\"baseReportCreatedAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"status\":\"PARSED\"" + "," + "\"statusReason\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabFindingReportsComparerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.report(GitLabComparedSecurityReportSelector::baseReportCreatedAt));
        values.add(selector.status());
        values.add(selector.statusReason());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabFindingReportsComparerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabFindingReportsComparerSelectorImpl::new,
                GitLabFindingReportsComparerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(Instant.parse("2024-05-01T10:15:30Z"), GitLabFindingReportsComparerStatus.PARSED, "x");
    }
}
