package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCarStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeTrainCarSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"duration\":1" + ","
            + "\"id\":\"x\"" + "," + "\"index\":1" + "," + "\"mergeRequest\":{\"allowCollaboration\": true}" + ","
            + "\"mergedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"pipeline\":{\"active\": true}" + ","
            + "\"status\":\"IDLE\"" + "," + "\"targetBranch\":\"x\"" + ","
            + "\"targetProject\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"user\":{\"active\": true}" + "," + "\"userPermissions\":{\"deleteMergeTrainCar\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabMergeTrainCarSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.duration());
        values.add(selector.id());
        values.add(selector.index());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.mergedAt());
        values.add(selector.pipeline(GitLabPipelineSelector::active));
        values.add(selector.status());
        values.add(selector.targetBranch());
        values.add(selector.targetProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userPermissions(GitLabCarPermissionsSelector::deleteMergeTrainCar));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeTrainCarSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMergeTrainCarSelectorImpl::new, GitLabMergeTrainCarSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        1,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        GitLabCarStatus.IDLE,
                        "x",
                        1.5,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true);
    }
}
