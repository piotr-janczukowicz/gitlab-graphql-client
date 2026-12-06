package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretsPermissionDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabProjectSecretsPermissionDeleteInputBuilder builder =
                GitLabProjectSecretsPermissionDeleteInputBuilder.builder(
                                ModelCatalogFixtures.projectSecretsPermissionDeleteInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenPrincipalIsNull() {
        final GitLabProjectSecretsPermissionDeleteInputBuilder builder =
                GitLabProjectSecretsPermissionDeleteInputBuilder.builder(
                                ModelCatalogFixtures.projectSecretsPermissionDeleteInput())
                        .principal(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("principal");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSecretsPermissionDeleteInput input =
                GitLabProjectSecretsPermissionDeleteInputBuilder.builder()
                        .projectPath("x")
                        .principal(GitLabPrincipalInputBuilder.builder()
                                .id(1)
                                .type(GitLabPrincipalType.USER)
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("principal", Map.ofEntries(entry("id", 1), entry("type", "USER"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSecretsPermissionDeleteInput input =
                GitLabProjectSecretsPermissionDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .principal(GitLabPrincipalInputBuilder.builder()
                                .id(1)
                                .type(GitLabPrincipalType.USER)
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("principal", Map.ofEntries(entry("id", 1), entry("type", "USER"))));
    }
}
