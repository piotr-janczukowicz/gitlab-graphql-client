package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabConfigureSastInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabConfigureSastInputBuilder builder = GitLabConfigureSastInputBuilder.builder(
                        ModelCatalogFixtures.configureSastInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenConfigurationIsNull() {
        final GitLabConfigureSastInputBuilder builder = GitLabConfigureSastInputBuilder.builder(
                        ModelCatalogFixtures.configureSastInput())
                .configuration(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("configuration");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabConfigureSastInput input = GitLabConfigureSastInputBuilder.builder()
                .projectPath("x")
                .configuration(GitLabSastCiConfigurationInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("configuration", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabConfigureSastInput input = GitLabConfigureSastInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .configuration(GitLabSastCiConfigurationInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("configuration", Map.ofEntries()));
    }
}
