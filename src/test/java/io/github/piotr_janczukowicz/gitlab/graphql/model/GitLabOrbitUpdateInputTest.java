package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabOrbitUpdateInputBuilder builder = GitLabOrbitUpdateInputBuilder.builder(
                        ModelCatalogFixtures.orbitUpdateInput())
                .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnabledIsNull() {
        final GitLabOrbitUpdateInputBuilder builder = GitLabOrbitUpdateInputBuilder.builder(
                        ModelCatalogFixtures.orbitUpdateInput())
                .enabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabled");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrbitUpdateInput input = GitLabOrbitUpdateInputBuilder.builder()
                .groupPath("x")
                .enabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("enabled", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrbitUpdateInput input = GitLabOrbitUpdateInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .enabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("groupPath", "x"), entry("enabled", true));
    }
}
