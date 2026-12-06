package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabPipelineSchedulePermissionsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"adminPipelineSchedule\":true" + "," + "\"playPipelineSchedule\":true" + ","
                    + "\"takeOwnershipPipelineSchedule\":true" + "," + "\"updatePipelineSchedule\":true" + "}";

    private static List<Object> readWithArguments(final GitLabPipelineSchedulePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminPipelineSchedule());
        values.add(selector.playPipelineSchedule());
        values.add(selector.takeOwnershipPipelineSchedule());
        values.add(selector.updatePipelineSchedule());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPipelineSchedulePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPipelineSchedulePermissionsSelectorImpl::new,
                GitLabPipelineSchedulePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}
