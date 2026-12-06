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
class GitLabLifecycleAttachWorkItemTypeInputTest {

    private static GitLabLifecycleAttachWorkItemTypeInputBuilder valid() {
        return GitLabLifecycleAttachWorkItemTypeInputBuilder.builder(
                ModelCatalogFixtures.lifecycleAttachWorkItemTypeInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("namespacePath", valid().namespacePath(null)),
                Arguments.of("workItemTypeId", valid().workItemTypeId(null)),
                Arguments.of("lifecycleId", valid().lifecycleId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabLifecycleAttachWorkItemTypeInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabLifecycleAttachWorkItemTypeInput input = GitLabLifecycleAttachWorkItemTypeInputBuilder.builder()
                .namespacePath("x")
                .workItemTypeId("x")
                .lifecycleId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("namespacePath", "x"), entry("workItemTypeId", "x"), entry("lifecycleId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabLifecycleAttachWorkItemTypeInput input = GitLabLifecycleAttachWorkItemTypeInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .workItemTypeId("x")
                .lifecycleId("x")
                .statusMappings(List.of(GitLabStatusMappingInputBuilder.builder()
                        .oldStatusId("x")
                        .newStatusId("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("workItemTypeId", "x"),
                        entry("lifecycleId", "x"),
                        entry(
                                "statusMappings",
                                List.of(Map.ofEntries(entry("oldStatusId", "x"), entry("newStatusId", "x")))));
    }
}
