package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretsPermissionDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabGroupSecretsPermissionDeleteInputBuilder builder =
                GitLabGroupSecretsPermissionDeleteInputBuilder.builder(
                                ModelCatalogFixtures.groupSecretsPermissionDeleteInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenPrincipalIsNull() {
        final GitLabGroupSecretsPermissionDeleteInputBuilder builder =
                GitLabGroupSecretsPermissionDeleteInputBuilder.builder(
                                ModelCatalogFixtures.groupSecretsPermissionDeleteInput())
                        .principal(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("principal");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGroupSecretsPermissionDeleteInput input = GitLabGroupSecretsPermissionDeleteInputBuilder.builder()
                .groupPath("x")
                .principal(GitLabPrincipalInputBuilder.builder()
                        .id(1)
                        .type(GitLabPrincipalType.USER)
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("groupPath", "x"),
                        entry("principal", Map.ofEntries(entry("id", 1), entry("type", "USER"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupSecretsPermissionDeleteInput input = GitLabGroupSecretsPermissionDeleteInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .principal(GitLabPrincipalInputBuilder.builder()
                        .id(1)
                        .type(GitLabPrincipalType.USER)
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("principal", Map.ofEntries(entry("id", 1), entry("type", "USER"))));
    }
}
