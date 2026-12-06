package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchProtectionInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBranchProtectionInput input =
                GitLabBranchProtectionInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBranchProtectionInput input = GitLabBranchProtectionInputBuilder.builder()
                .mergeAccessLevels(
                        List.of(GitLabMergeAccessLevelInputBuilder.builder().build()))
                .pushAccessLevels(
                        List.of(GitLabPushAccessLevelInputBuilder.builder().build()))
                .allowForcePush(true)
                .codeOwnerApprovalRequired(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("mergeAccessLevels", List.of(Map.ofEntries())),
                        entry("pushAccessLevels", List.of(Map.ofEntries())),
                        entry("allowForcePush", true),
                        entry("codeOwnerApprovalRequired", true));
    }
}
