package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeTrainEnforcement;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabResourceGroupsProcessMode;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCiCdSettingSelectorImplTest {

    private static final String RESPONSE = "{" + "\"crossProjectPushForJobTokenAllowed\":true" + ","
            + "\"displayPipelineVariables\":true" + "," + "\"groupRunnersEnabled\":true" + ","
            + "\"inboundJobTokenScopeEnabled\":true" + "," + "\"jobTokenScopeEnabled\":true" + ","
            + "\"keepLatestArtifact\":true" + "," + "\"maxPipelinesPerMergeTrain\":1" + ","
            + "\"mergePipelinesEnabled\":true" + "," + "\"mergeTrainEnforcement\":\"ALLOW_BYPASS\"" + ","
            + "\"mergeTrainsEnabled\":true" + "," + "\"mergeTrainsSkipTrainAllowed\":true" + ","
            + "\"pipelineVariablesMinimumOverrideRole\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"pushRepositoryForJobTokenAllowed\":true"
            + "," + "\"resourceGroupDefaultProcessMode\":\"UNORDERED\"" + "," + "\"skipBranchPipelinesForMrs\":true"
            + "}";

    private static List<Object> readWithArguments(final GitLabProjectCiCdSettingSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.crossProjectPushForJobTokenAllowed());
        values.add(selector.displayPipelineVariables());
        values.add(selector.groupRunnersEnabled());
        values.add(selector.inboundJobTokenScopeEnabled());
        values.add(selector.jobTokenScopeEnabled());
        values.add(selector.keepLatestArtifact());
        values.add(selector.maxPipelinesPerMergeTrain());
        values.add(selector.mergePipelinesEnabled());
        values.add(selector.mergeTrainEnforcement());
        values.add(selector.mergeTrainsEnabled());
        values.add(selector.mergeTrainsSkipTrainAllowed());
        values.add(selector.pipelineVariablesMinimumOverrideRole());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.pushRepositoryForJobTokenAllowed());
        values.add(selector.resourceGroupDefaultProcessMode());
        values.add(selector.skipBranchPipelinesForMrs());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectCiCdSettingSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectCiCdSettingSelectorImpl::new,
                GitLabProjectCiCdSettingSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        1,
                        true,
                        GitLabMergeTrainEnforcement.ALLOW_BYPASS,
                        true,
                        true,
                        "x",
                        1.5,
                        true,
                        GitLabResourceGroupsProcessMode.UNORDERED,
                        true);
    }
}
