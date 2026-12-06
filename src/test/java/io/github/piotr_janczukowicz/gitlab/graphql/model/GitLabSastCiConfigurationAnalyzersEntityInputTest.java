package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSastCiConfigurationAnalyzersEntityInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabSastCiConfigurationAnalyzersEntityInputBuilder builder =
                GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder(
                                ModelCatalogFixtures.sastCiConfigurationAnalyzersEntityInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnabledIsNull() {
        final GitLabSastCiConfigurationAnalyzersEntityInputBuilder builder =
                GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder(
                                ModelCatalogFixtures.sastCiConfigurationAnalyzersEntityInput())
                        .enabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabled");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSastCiConfigurationAnalyzersEntityInput input =
                GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder()
                        .name("x")
                        .enabled(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("enabled", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSastCiConfigurationAnalyzersEntityInput input =
                GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder()
                        .name("x")
                        .enabled(true)
                        .variables(List.of(GitLabSastCiConfigurationEntityInputBuilder.builder()
                                .field("x")
                                .defaultValue("x")
                                .value("x")
                                .build()))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("enabled", true),
                        entry(
                                "variables",
                                List.of(Map.ofEntries(
                                        entry("field", "x"), entry("defaultValue", "x"), entry("value", "x")))));
    }
}
