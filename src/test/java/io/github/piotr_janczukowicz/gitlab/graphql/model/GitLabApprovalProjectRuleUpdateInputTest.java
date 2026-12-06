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
class GitLabApprovalProjectRuleUpdateInputTest {

    private static GitLabApprovalProjectRuleUpdateInputBuilder valid() {
        return GitLabApprovalProjectRuleUpdateInputBuilder.builder(
                ModelCatalogFixtures.approvalProjectRuleUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("approvalsRequired", valid().approvalsRequired(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabApprovalProjectRuleUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabApprovalProjectRuleUpdateInput input = GitLabApprovalProjectRuleUpdateInputBuilder.builder()
                .id("x")
                .name("x")
                .approvalsRequired(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("name", "x"), entry("approvalsRequired", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabApprovalProjectRuleUpdateInput input = GitLabApprovalProjectRuleUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .name("x")
                .approvalsRequired(1)
                .userIds(List.of("x"))
                .groupIds(List.of("x"))
                .coverageMinimumThreshold(1.5)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("name", "x"),
                        entry("approvalsRequired", 1),
                        entry("userIds", List.of("x")),
                        entry("groupIds", List.of("x")),
                        entry("coverageMinimumThreshold", 1.5));
    }
}
