package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDetailedImportStatusSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"lastError\":\"x\"" + ","
            + "\"lastSuccessfulUpdateAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"lastUpdateAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"lastUpdateStartedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"x\"" + ","
            + "\"url\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDetailedImportStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.lastError());
        values.add(selector.lastSuccessfulUpdateAt());
        values.add(selector.lastUpdateAt());
        values.add(selector.lastUpdateStartedAt());
        values.add(selector.status());
        values.add(selector.url());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDetailedImportStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDetailedImportStatusSelectorImpl::new,
                GitLabDetailedImportStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x");
    }
}
