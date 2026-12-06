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
class GitLabAiAdditionalContextInputTest {

    private static GitLabAiAdditionalContextInputBuilder valid() {
        return GitLabAiAdditionalContextInputBuilder.builder(ModelCatalogFixtures.aiAdditionalContextInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("category", valid().category(null)),
                Arguments.of("content", valid().content(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAiAdditionalContextInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiAdditionalContextInput input = GitLabAiAdditionalContextInputBuilder.builder()
                .id("x")
                .category(GitLabAiAdditionalContextCategory.FILE)
                .content("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("category", "FILE"), entry("content", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiAdditionalContextInput input = GitLabAiAdditionalContextInputBuilder.builder()
                .id("x")
                .category(GitLabAiAdditionalContextCategory.FILE)
                .content("x")
                .metadata(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("id", "x"),
                        entry("category", "FILE"),
                        entry("content", "x"),
                        entry("metadata", GitLabJson.of("text")));
    }
}
