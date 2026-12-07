package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceLastSyncStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkforceSyncStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"lastSuccessfulSyncAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"matchedCount\":1" + "," + "\"status\":\"NEVER_RUN\"" + "," + "\"unmatchedCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabWorkforceSyncStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastSuccessfulSyncAt());
        values.add(selector.matchedCount());
        values.add(selector.status());
        values.add(selector.unmatchedCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkforceSyncStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkforceSyncStatusSelectorImpl::new,
                GitLabWorkforceSyncStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(Instant.parse("2024-05-01T10:15:30Z"), 1, GitLabWorkforceLastSyncStatus.NEVER_RUN, 1);
    }
}
