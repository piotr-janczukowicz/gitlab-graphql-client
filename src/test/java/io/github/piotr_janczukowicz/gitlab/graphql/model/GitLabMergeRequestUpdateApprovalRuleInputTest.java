package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabMergeRequestUpdateApprovalRuleInputTest {

    private static GitLabMergeRequestUpdateApprovalRuleInputBuilder valid() {
        return GitLabMergeRequestUpdateApprovalRuleInputBuilder.builder(
                ModelCatalogFixtures.mergeRequestUpdateApprovalRuleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("iid", valid().iid(null)),
                Arguments.of("approvalsRequired", valid().approvalsRequired(null)),
                Arguments.of("approvalRuleId", valid().approvalRuleId(null)),
                Arguments.of("name", valid().name(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabMergeRequestUpdateApprovalRuleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeRequestUpdateApprovalRuleInput input =
                GitLabMergeRequestUpdateApprovalRuleInputBuilder.builder()
                        .projectPath("x")
                        .iid("x")
                        .approvalsRequired(1)
                        .approvalRuleId(1)
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("approvalsRequired", 1),
                        entry("approvalRuleId", 1),
                        entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeRequestUpdateApprovalRuleInput input =
                GitLabMergeRequestUpdateApprovalRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .iid("x")
                        .approvalsRequired(1)
                        .approvalRuleId(1)
                        .name("x")
                        .groupIds(List.of("x"))
                        .userIds(List.of("x"))
                        .removeHiddenGroups(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("iid", "x"),
                        entry("approvalsRequired", 1),
                        entry("approvalRuleId", 1),
                        entry("name", "x"),
                        entry("groupIds", List.of("x")),
                        entry("userIds", List.of("x")),
                        entry("removeHiddenGroups", true));
    }
}
