package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTestReportSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"id\":\"x\"" + "," + "\"state\":\"PASSED\"" + "," + "\"usesLegacyIid\":true" + "}";

    private static List<Object> readWithArguments(final GitLabTestReportSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.state());
        values.add(selector.usesLegacyIid());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTestReportSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabTestReportSelectorImpl::new, GitLabTestReportSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, Instant.parse("2024-05-01T10:15:30Z"), "x", GitLabTestReportState.PASSED, true);
    }
}
