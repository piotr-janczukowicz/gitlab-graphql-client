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
class GitLabArtifactRegistryUpstreamRepositoryDissociateInputTest {

    private static GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder valid() {
        return GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder.builder(
                ModelCatalogFixtures.artifactRegistryUpstreamRepositoryDissociateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("format", valid().format(null)),
                Arguments.of("associationId", valid().associationId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryUpstreamRepositoryDissociateInput input =
                GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder.builder()
                        .name("x")
                        .format(GitLabArtifactRegistryRepositoryFormat.DOCKER)
                        .associationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("name", "x"), entry("format", "DOCKER"), entry("associationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryUpstreamRepositoryDissociateInput input =
                GitLabArtifactRegistryUpstreamRepositoryDissociateInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .format(GitLabArtifactRegistryRepositoryFormat.DOCKER)
                        .associationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("format", "DOCKER"),
                        entry("associationId", "x"));
    }
}
