package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPushAccessLevelInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPushAccessLevelInput input =
                GitLabPushAccessLevelInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPushAccessLevelInput input = GitLabPushAccessLevelInputBuilder.builder()
                .accessLevel(1)
                .userId("x")
                .groupId("x")
                .memberRoleId("x")
                .deployKeyId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("accessLevel", 1),
                        entry("userId", "x"),
                        entry("groupId", "x"),
                        entry("memberRoleId", "x"),
                        entry("deployKeyId", "x"));
    }
}
