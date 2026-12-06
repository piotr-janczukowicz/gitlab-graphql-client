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
class GitLabArtifactRegistryRoleGrantInputTest {

    private static GitLabArtifactRegistryRoleGrantInputBuilder valid() {
        return GitLabArtifactRegistryRoleGrantInputBuilder.builder(
                ModelCatalogFixtures.artifactRegistryRoleGrantInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("assigneeId", valid().assigneeId(null)),
                Arguments.of("resourceId", valid().resourceId(null)),
                Arguments.of("role", valid().role(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabArtifactRegistryRoleGrantInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryRoleGrantInput input = GitLabArtifactRegistryRoleGrantInputBuilder.builder()
                .assigneeId("x")
                .resourceId("x")
                .role(GitLabArtifactRegistryRole.ARTIFACT_VIEWER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("assigneeId", "x"), entry("resourceId", "x"), entry("role", "ARTIFACT_VIEWER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryRoleGrantInput input = GitLabArtifactRegistryRoleGrantInputBuilder.builder()
                .clientMutationId("x")
                .assigneeId("x")
                .resourceId("x")
                .role(GitLabArtifactRegistryRole.ARTIFACT_VIEWER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("assigneeId", "x"),
                        entry("resourceId", "x"),
                        entry("role", "ARTIFACT_VIEWER"));
    }
}
