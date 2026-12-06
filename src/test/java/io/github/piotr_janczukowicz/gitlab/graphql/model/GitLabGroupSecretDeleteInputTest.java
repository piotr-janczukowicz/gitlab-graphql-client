package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabGroupSecretDeleteInputBuilder builder = GitLabGroupSecretDeleteInputBuilder.builder(
                        ModelCatalogFixtures.groupSecretDeleteInput())
                .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGroupSecretDeleteInputBuilder builder = GitLabGroupSecretDeleteInputBuilder.builder(
                        ModelCatalogFixtures.groupSecretDeleteInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGroupSecretDeleteInput input = GitLabGroupSecretDeleteInputBuilder.builder()
                .groupPath("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupSecretDeleteInput input = GitLabGroupSecretDeleteInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("groupPath", "x"), entry("name", "x"));
    }
}
