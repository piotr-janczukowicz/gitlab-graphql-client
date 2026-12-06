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
class GitLabWorkItemAvailabilityToggleInputTest {

    private static GitLabWorkItemAvailabilityToggleInputBuilder valid() {
        return GitLabWorkItemAvailabilityToggleInputBuilder.builder(
                ModelCatalogFixtures.workItemAvailabilityToggleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fullPath", valid().fullPath(null)),
                Arguments.of("workItemTypeId", valid().workItemTypeId(null)),
                Arguments.of("action", valid().action(null)),
                Arguments.of("scope", valid().scope(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabWorkItemAvailabilityToggleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemAvailabilityToggleInput input = GitLabWorkItemAvailabilityToggleInputBuilder.builder()
                .fullPath("x")
                .workItemTypeId("x")
                .action(GitLabWorkItemAvailabilityAction.ENABLE)
                .scope(GitLabWorkItemAvailabilityScope.THIS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fullPath", "x"),
                        entry("workItemTypeId", "x"),
                        entry("action", "ENABLE"),
                        entry("scope", "THIS"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemAvailabilityToggleInput input = GitLabWorkItemAvailabilityToggleInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .workItemTypeId("x")
                .action(GitLabWorkItemAvailabilityAction.ENABLE)
                .scope(GitLabWorkItemAvailabilityScope.THIS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("workItemTypeId", "x"),
                        entry("action", "ENABLE"),
                        entry("scope", "THIS"));
    }
}
