package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanProfileProjectStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"buildId\":\"x\"" + "," + "\"consecutiveFailureCount\":1" + ","
            + "\"consecutiveSuccessCount\":1" + "," + "\"lastScanAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"scanProfile\":{\"configuration\": \"text\"}" + "," + "\"status\":\"NOT_CONFIGURED\"" + "}";

    private static List<Object> readWithArguments(final GitLabScanProfileProjectStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buildId());
        values.add(selector.consecutiveFailureCount());
        values.add(selector.consecutiveSuccessCount());
        values.add(selector.lastScanAt());
        values.add(selector.scanProfile(GitLabScanProfileTypeSelector::configuration));
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanProfileProjectStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanProfileProjectStatusSelectorImpl::new,
                GitLabScanProfileProjectStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        1,
                        1,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabJson.of("text"),
                        GitLabScanProfileStatus.NOT_CONFIGURED);
    }
}
