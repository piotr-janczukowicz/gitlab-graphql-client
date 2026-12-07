package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiGovernanceSessionUsageUnavailableReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceSessionUsageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"credits\":1.5" + "," + "\"primaryModel\":\"x\"" + "," + "\"status\":\"AVAILABLE\"" + ","
                    + "\"unavailableReason\":\"NOT_BILLED\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceSessionUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.credits());
        values.add(selector.primaryModel());
        values.add(selector.status());
        values.add(selector.unavailableReason());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceSessionUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceSessionUsageSelectorImpl::new,
                GitLabAiGovernanceSessionUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5,
                        "x",
                        GitLabAiGovernanceSessionUsageStatus.AVAILABLE,
                        GitLabAiGovernanceSessionUsageUnavailableReason.NOT_BILLED,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
