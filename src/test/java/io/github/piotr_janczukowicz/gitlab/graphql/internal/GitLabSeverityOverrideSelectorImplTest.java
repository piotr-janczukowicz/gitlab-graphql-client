package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSeverityOverrideSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"author\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"newSeverity\":\"INFO\"" + "," + "\"originalSeverity\":\"INFO\"" + "}";

    private static List<Object> readWithArguments(final GitLabSeverityOverrideSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.newSeverity());
        values.add(selector.originalSeverity());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSeverityOverrideSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSeverityOverrideSelectorImpl::new,
                GitLabSeverityOverrideSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabVulnerabilitySeverity.INFO,
                        GitLabVulnerabilitySeverity.INFO);
    }
}
