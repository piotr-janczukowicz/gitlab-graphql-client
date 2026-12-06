package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastProfileScheduleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"cadence\":{\"duration\": 1}" + ","
            + "\"id\":\"x\"" + "," + "\"nextRunAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"ownerValid\":true" + ","
            + "\"startsAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"timezone\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastProfileScheduleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.cadence(GitLabDastProfileCadenceSelector::duration));
        values.add(selector.id());
        values.add(selector.nextRunAt());
        values.add(selector.ownerValid());
        values.add(selector.startsAt());
        values.add(selector.timezone());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastProfileScheduleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastProfileScheduleSelectorImpl::new,
                GitLabDastProfileScheduleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        1,
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
