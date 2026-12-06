package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSastCiConfigurationInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSastCiConfigurationInput input =
                GitLabSastCiConfigurationInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSastCiConfigurationInput input = GitLabSastCiConfigurationInputBuilder.builder()
                .global(List.of(GitLabSastCiConfigurationEntityInputBuilder.builder()
                        .field("x")
                        .defaultValue("x")
                        .value("x")
                        .build()))
                .pipeline(List.of(GitLabSastCiConfigurationEntityInputBuilder.builder()
                        .field("x")
                        .defaultValue("x")
                        .value("x")
                        .build()))
                .analyzers(List.of(GitLabSastCiConfigurationAnalyzersEntityInputBuilder.builder()
                        .name("x")
                        .enabled(true)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry(
                                "global",
                                List.of(Map.ofEntries(
                                        entry("field", "x"), entry("defaultValue", "x"), entry("value", "x")))),
                        entry(
                                "pipeline",
                                List.of(Map.ofEntries(
                                        entry("field", "x"), entry("defaultValue", "x"), entry("value", "x")))),
                        entry("analyzers", List.of(Map.ofEntries(entry("name", "x"), entry("enabled", true)))));
    }
}
