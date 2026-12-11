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
class GitLabArtifactCentralContainerTagDeleteInputTest {

    private static GitLabArtifactCentralContainerTagDeleteInputBuilder valid() {
        return GitLabArtifactCentralContainerTagDeleteInputBuilder.builder(
                ModelCatalogFixtures.artifactCentralContainerTagDeleteInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("imageId", valid().imageId(null)),
                Arguments.of("tagName", valid().tagName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabArtifactCentralContainerTagDeleteInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactCentralContainerTagDeleteInput input =
                GitLabArtifactCentralContainerTagDeleteInputBuilder.builder()
                        .name("x")
                        .imageId("x")
                        .tagName("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("imageId", "x"), entry("tagName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactCentralContainerTagDeleteInput input =
                GitLabArtifactCentralContainerTagDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .imageId("x")
                        .tagName("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("imageId", "x"),
                        entry("tagName", "x"));
    }
}
