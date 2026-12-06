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
class GitLabArtifactRegistryManifestDeleteInputTest {

    private static GitLabArtifactRegistryManifestDeleteInputBuilder valid() {
        return GitLabArtifactRegistryManifestDeleteInputBuilder.builder(
                ModelCatalogFixtures.artifactRegistryManifestDeleteInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("imageId", valid().imageId(null)),
                Arguments.of("digest", valid().digest(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabArtifactRegistryManifestDeleteInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryManifestDeleteInput input =
                GitLabArtifactRegistryManifestDeleteInputBuilder.builder()
                        .name("x")
                        .imageId("x")
                        .digest("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("imageId", "x"), entry("digest", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryManifestDeleteInput input =
                GitLabArtifactRegistryManifestDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .imageId("x")
                        .digest("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("imageId", "x"),
                        entry("digest", "x"));
    }
}
