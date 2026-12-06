package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDevopsAdoptionSnapshotSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"codeOwnersUsedCount\":1" + "," + "\"coverageFuzzingEnabledCount\":1"
            + "," + "\"dastEnabledCount\":1" + "," + "\"dependencyScanningEnabledCount\":1" + ","
            + "\"deploySucceeded\":true" + "," + "\"endTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"issueOpened\":true"
            + "," + "\"mergeRequestApproved\":true" + "," + "\"mergeRequestOpened\":true" + ","
            + "\"pipelineSucceeded\":true" + "," + "\"recordedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"runnerConfigured\":true" + "," + "\"sastEnabledCount\":1" + ","
            + "\"startTime\":\"2024-05-01T10:15:30Z\"" + "," + "\"totalProjectsCount\":1" + ","
            + "\"vulnerabilityManagementUsedCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabDevopsAdoptionSnapshotSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.codeOwnersUsedCount());
        values.add(selector.coverageFuzzingEnabledCount());
        values.add(selector.dastEnabledCount());
        values.add(selector.dependencyScanningEnabledCount());
        values.add(selector.deploySucceeded());
        values.add(selector.endTime());
        values.add(selector.issueOpened());
        values.add(selector.mergeRequestApproved());
        values.add(selector.mergeRequestOpened());
        values.add(selector.pipelineSucceeded());
        values.add(selector.recordedAt());
        values.add(selector.runnerConfigured());
        values.add(selector.sastEnabledCount());
        values.add(selector.startTime());
        values.add(selector.totalProjectsCount());
        values.add(selector.vulnerabilityManagementUsedCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDevopsAdoptionSnapshotSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDevopsAdoptionSnapshotSelectorImpl::new,
                GitLabDevopsAdoptionSnapshotSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        1,
                        1,
                        1,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        1);
    }
}
