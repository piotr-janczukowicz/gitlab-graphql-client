package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectTargetBranchRuleCreateInputTest {

    private static GitLabProjectTargetBranchRuleCreateInputBuilder valid() {
        return GitLabProjectTargetBranchRuleCreateInputBuilder.builder(
                ModelCatalogFixtures.projectTargetBranchRuleCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("targetBranch", valid().targetBranch(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectTargetBranchRuleCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectTargetBranchRuleCreateInput input = GitLabProjectTargetBranchRuleCreateInputBuilder.builder()
                .projectId("x")
                .name("x")
                .targetBranch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectId", "x"), entry("name", "x"), entry("targetBranch", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectTargetBranchRuleCreateInput input = GitLabProjectTargetBranchRuleCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectId("x")
                .name("x")
                .targetBranch("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectId", "x"),
                        entry("name", "x"),
                        entry("targetBranch", "x"));
    }
}
