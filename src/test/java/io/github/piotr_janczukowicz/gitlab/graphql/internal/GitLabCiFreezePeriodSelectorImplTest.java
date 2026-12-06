package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiFreezePeriodStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiFreezePeriodSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cronTimezone\":\"x\"" + "," + "\"endCron\":\"x\"" + ","
            + "\"endTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"startCron\":\"x\"" + ","
            + "\"startTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"status\":\"ACTIVE\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiFreezePeriodSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cronTimezone());
        values.add(selector.endCron());
        values.add(selector.endTime());
        values.add(selector.startCron());
        values.add(selector.startTime());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiFreezePeriodSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiFreezePeriodSelectorImpl::new,
                GitLabCiFreezePeriodSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        GitLabCiFreezePeriodStatus.ACTIVE);
    }
}
