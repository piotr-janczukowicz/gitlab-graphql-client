package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComparedSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComparedSecurityReportSelectorImplTest {

    private static final String RESPONSE = "{" + "\"added\":[{\"aiResolutionEnabled\": true}]" + ","
            + "\"baseReportCreatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"baseReportOutOfDate\":true" + ","
            + "\"fixed\":[{\"aiResolutionEnabled\": true}]" + "," + "\"headReportCreatedAt\":\"2024-05-01T10:15:30Z\""
            + "}";

    private static List<Object> readWithArguments(final GitLabComparedSecurityReportSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.added(GitLabComparedSecurityReportFindingSelector::aiResolutionEnabled));
        values.add(selector.baseReportCreatedAt());
        values.add(selector.baseReportOutOfDate());
        values.add(selector.fixed(GitLabComparedSecurityReportFindingSelector::aiResolutionEnabled));
        values.add(selector.headReportCreatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComparedSecurityReportSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComparedSecurityReportSelectorImpl::new,
                GitLabComparedSecurityReportSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(true),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        List.of(true),
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
