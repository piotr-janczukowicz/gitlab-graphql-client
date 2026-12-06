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
class GitLabMlModelVersionEditInputTest {

    private static GitLabMlModelVersionEditInputBuilder valid() {
        return GitLabMlModelVersionEditInputBuilder.builder(ModelCatalogFixtures.mlModelVersionEditInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("modelId", valid().modelId(null)),
                Arguments.of("version", valid().version(null)),
                Arguments.of("description", valid().description(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabMlModelVersionEditInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMlModelVersionEditInput input = GitLabMlModelVersionEditInputBuilder.builder()
                .projectPath("x")
                .modelId("x")
                .version("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("modelId", "x"),
                        entry("version", "x"),
                        entry("description", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMlModelVersionEditInput input = GitLabMlModelVersionEditInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .modelId("x")
                .version("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("modelId", "x"),
                        entry("version", "x"),
                        entry("description", "x"));
    }
}
