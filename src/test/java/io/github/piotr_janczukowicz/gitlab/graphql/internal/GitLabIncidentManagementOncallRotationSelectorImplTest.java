package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallShiftSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallParticipantTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationActivePeriodTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationUnitEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIncidentManagementOncallRotationSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"activePeriod\":{\"endTime\": \"x\"}" + ","
            + "\"endsAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"length\":1" + ","
            + "\"lengthUnit\":\"HOURS\"" + "," + "\"name\":\"x\"" + ","
            + "\"participants\":{\"nodes\": [{\"colorPalette\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"shifts\":{\"nodes\": [{\"endsAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"startsAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabIncidentManagementOncallRotationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.activePeriod(GitLabOncallRotationActivePeriodTypeSelector::endTime));
        values.add(selector.endsAt());
        values.add(selector.id());
        values.add(selector.length());
        values.add(selector.lengthUnit());
        values.add(selector.name());
        values.add(selector.participants(Paging.first(1), GitLabOncallParticipantTypeSelector::colorPalette));
        values.add(selector.shifts(
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                Paging.first(1),
                GitLabIncidentManagementOncallShiftSelector::endsAt));
        values.add(selector.startsAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabIncidentManagementOncallRotationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabIncidentManagementOncallRotationSelectorImpl::new,
                GitLabIncidentManagementOncallRotationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        GitLabOncallRotationUnitEnum.HOURS,
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
