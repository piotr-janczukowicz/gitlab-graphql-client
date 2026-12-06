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
class GitLabWorkItemSavedViewCreateInputTest {

    private static GitLabWorkItemSavedViewCreateInputBuilder valid() {
        return GitLabWorkItemSavedViewCreateInputBuilder.builder(ModelCatalogFixtures.workItemSavedViewCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("namespacePath", valid().namespacePath(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("filters", valid().filters(null)),
                Arguments.of("displaySettings", valid().displaySettings(null)),
                Arguments.of("sort", valid().sort(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabWorkItemSavedViewCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemSavedViewCreateInput input = GitLabWorkItemSavedViewCreateInputBuilder.builder()
                .namespacePath("x")
                .name("x")
                .filters(GitLabWorkItemSavedViewFilterInputBuilder.builder().build())
                .displaySettings(GitLabJson.of("text"))
                .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("namespacePath", "x"),
                        entry("name", "x"),
                        entry("filters", Map.ofEntries()),
                        entry("displaySettings", GitLabJson.of("text")),
                        entry("sort", "CLOSED_AT_ASC"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemSavedViewCreateInput input = GitLabWorkItemSavedViewCreateInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .name("x")
                .description("x")
                .filters(GitLabWorkItemSavedViewFilterInputBuilder.builder().build())
                .displaySettings(GitLabJson.of("text"))
                .sort(GitLabWorkItemSort.CLOSED_AT_ASC)
                .privateValue(true)
                .isPrivate(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("filters", Map.ofEntries()),
                        entry("displaySettings", GitLabJson.of("text")),
                        entry("sort", "CLOSED_AT_ASC"),
                        entry("private", true),
                        entry("isPrivate", true));
    }
}
