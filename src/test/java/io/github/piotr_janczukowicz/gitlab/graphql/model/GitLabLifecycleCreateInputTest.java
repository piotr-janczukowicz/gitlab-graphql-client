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
class GitLabLifecycleCreateInputTest {

    private static GitLabLifecycleCreateInputBuilder valid() {
        return GitLabLifecycleCreateInputBuilder.builder(ModelCatalogFixtures.lifecycleCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("namespacePath", valid().namespacePath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("statuses", valid().statuses(null)),
                Arguments.of("defaultOpenStatusIndex", valid().defaultOpenStatusIndex(null)),
                Arguments.of("defaultClosedStatusIndex", valid().defaultClosedStatusIndex(null)),
                Arguments.of("defaultDuplicateStatusIndex", valid().defaultDuplicateStatusIndex(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabLifecycleCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabLifecycleCreateInput input = GitLabLifecycleCreateInputBuilder.builder()
                .namespacePath("x")
                .name("x")
                .statuses(List.of(GitLabWorkItemStatusInputBuilder.builder().build()))
                .defaultOpenStatusIndex(1)
                .defaultClosedStatusIndex(1)
                .defaultDuplicateStatusIndex(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("namespacePath", "x"),
                        entry("name", "x"),
                        entry("statuses", List.of(Map.ofEntries())),
                        entry("defaultOpenStatusIndex", 1),
                        entry("defaultClosedStatusIndex", 1),
                        entry("defaultDuplicateStatusIndex", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabLifecycleCreateInput input = GitLabLifecycleCreateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .name("x")
                .statuses(List.of(GitLabWorkItemStatusInputBuilder.builder().build()))
                .defaultOpenStatusIndex(1)
                .defaultClosedStatusIndex(1)
                .defaultDuplicateStatusIndex(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("name", "x"),
                        entry("statuses", List.of(Map.ofEntries())),
                        entry("defaultOpenStatusIndex", 1),
                        entry("defaultClosedStatusIndex", 1),
                        entry("defaultDuplicateStatusIndex", 1));
    }
}
