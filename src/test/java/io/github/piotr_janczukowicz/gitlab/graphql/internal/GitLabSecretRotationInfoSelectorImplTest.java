package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretRotationStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecretRotationInfoSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"lastReminderAt\":\"2024-05-01T10:15:30Z\"" + ","
                    + "\"nextReminderAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"rotationIntervalDays\":1" + ","
                    + "\"status\":\"OK\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecretRotationInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.lastReminderAt());
        values.add(selector.nextReminderAt());
        values.add(selector.rotationIntervalDays());
        values.add(selector.status());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecretRotationInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecretRotationInfoSelectorImpl::new,
                GitLabSecretRotationInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        GitLabSecretRotationStatus.OK,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
