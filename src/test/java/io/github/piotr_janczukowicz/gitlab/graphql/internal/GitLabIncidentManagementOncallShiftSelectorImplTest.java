package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallParticipantTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIncidentManagementOncallShiftSelectorImplTest {

    private static final String RESPONSE = "{" + "\"endsAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"participant\":{\"colorPalette\": \"x\"}" + "," + "\"startsAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabIncidentManagementOncallShiftSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.endsAt());
        values.add(selector.participant(GitLabOncallParticipantTypeSelector::colorPalette));
        values.add(selector.startsAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIncidentManagementOncallShiftSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIncidentManagementOncallShiftSelectorImpl::new,
                GitLabIncidentManagementOncallShiftSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", Instant.parse("2024-05-01T10:15:30Z"));
    }
}
