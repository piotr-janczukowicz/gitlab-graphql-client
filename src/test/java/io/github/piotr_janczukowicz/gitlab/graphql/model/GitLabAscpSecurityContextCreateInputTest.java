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
class GitLabAscpSecurityContextCreateInputTest {

    private static GitLabAscpSecurityContextCreateInputBuilder valid() {
        return GitLabAscpSecurityContextCreateInputBuilder.builder(
                ModelCatalogFixtures.ascpSecurityContextCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("componentId", valid().componentId(null)),
                Arguments.of("scanId", valid().scanId(null)),
                Arguments.of("guidelines", valid().guidelines(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabAscpSecurityContextCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAscpSecurityContextCreateInput input = GitLabAscpSecurityContextCreateInputBuilder.builder()
                .projectPath("x")
                .componentId("x")
                .scanId("x")
                .guidelines(List.of(GitLabAscpSecurityGuidelineInputBuilder.builder()
                        .name("x")
                        .operation("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("componentId", "x"),
                        entry("scanId", "x"),
                        entry("guidelines", List.of(Map.ofEntries(entry("name", "x"), entry("operation", "x")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAscpSecurityContextCreateInput input = GitLabAscpSecurityContextCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .componentId("x")
                .scanId("x")
                .summary("x")
                .authenticationModel("x")
                .authorizationModel("x")
                .dataSensitivity("x")
                .securityBoundary(List.of(GitLabAscpSecurityBoundary.NETWORK_ACCESS))
                .guidelines(List.of(GitLabAscpSecurityGuidelineInputBuilder.builder()
                        .name("x")
                        .operation("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("componentId", "x"),
                        entry("scanId", "x"),
                        entry("summary", "x"),
                        entry("authenticationModel", "x"),
                        entry("authorizationModel", "x"),
                        entry("dataSensitivity", "x"),
                        entry("securityBoundary", List.of("NETWORK_ACCESS")),
                        entry("guidelines", List.of(Map.ofEntries(entry("name", "x"), entry("operation", "x")))));
    }
}
