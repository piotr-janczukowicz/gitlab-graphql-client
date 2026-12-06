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
class GitLabWorkItemBulkMoveInputTest {

    private static GitLabWorkItemBulkMoveInputBuilder valid() {
        return GitLabWorkItemBulkMoveInputBuilder.builder(ModelCatalogFixtures.workItemBulkMoveInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ids", valid().ids(null)),
                Arguments.of("sourceFullPath", valid().sourceFullPath(null)),
                Arguments.of("targetFullPath", valid().targetFullPath(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabWorkItemBulkMoveInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemBulkMoveInput input = GitLabWorkItemBulkMoveInputBuilder.builder()
                .ids(List.of("x"))
                .sourceFullPath("x")
                .targetFullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("ids", List.of("x")), entry("sourceFullPath", "x"), entry("targetFullPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemBulkMoveInput input = GitLabWorkItemBulkMoveInputBuilder.builder()
                .clientMutationId("x")
                .ids(List.of("x"))
                .sourceFullPath("x")
                .targetFullPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("ids", List.of("x")),
                        entry("sourceFullPath", "x"),
                        entry("targetFullPath", "x"));
    }
}
