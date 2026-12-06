package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectSecretsPermissionUpdateInputTest {

    private static GitLabProjectSecretsPermissionUpdateInputBuilder valid() {
        return GitLabProjectSecretsPermissionUpdateInputBuilder.builder(
                ModelCatalogFixtures.projectSecretsPermissionUpdateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("principal", valid().principal(null)),
                Arguments.of("actions", valid().actions(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabProjectSecretsPermissionUpdateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSecretsPermissionUpdateInput input =
                GitLabProjectSecretsPermissionUpdateInputBuilder.builder()
                        .projectPath("x")
                        .principal(GitLabPrincipalInputBuilder.builder()
                                .id(1)
                                .type(GitLabPrincipalType.USER)
                                .build())
                        .actions(List.of(GitLabSecretsManagementAction.READ))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("principal", Map.ofEntries(entry("id", 1), entry("type", "USER"))),
                        entry("actions", List.of("READ")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSecretsPermissionUpdateInput input =
                GitLabProjectSecretsPermissionUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .principal(GitLabPrincipalInputBuilder.builder()
                                .id(1)
                                .type(GitLabPrincipalType.USER)
                                .build())
                        .actions(List.of(GitLabSecretsManagementAction.READ))
                        .expiredAt(LocalDate.of(2024, 5, 1))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("principal", Map.ofEntries(entry("id", 1), entry("type", "USER"))),
                        entry("actions", List.of("READ")),
                        entry("expiredAt", "2024-05-01"));
    }
}
