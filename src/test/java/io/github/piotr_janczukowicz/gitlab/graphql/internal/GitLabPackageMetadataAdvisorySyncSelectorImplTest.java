package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAdvisorySyncState;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageMetadataAdvisorySyncSelectorImplTest {

    private static final String RESPONSE = "{" + "\"lastSyncedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"purlType\":\"x\"" + "," + "\"status\":\"DISABLED\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageMetadataAdvisorySyncSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.lastSyncedAt());
        values.add(selector.purlType());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageMetadataAdvisorySyncSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageMetadataAdvisorySyncSelectorImpl::new,
                GitLabPackageMetadataAdvisorySyncSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), "x", GitLabPackageMetadataAdvisorySyncState.DISABLED);
    }
}
