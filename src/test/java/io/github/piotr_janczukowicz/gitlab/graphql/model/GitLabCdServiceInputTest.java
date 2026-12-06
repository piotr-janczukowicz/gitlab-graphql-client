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
class GitLabCdServiceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCdServiceInputBuilder builder = GitLabCdServiceInputBuilder.builder(
                        ModelCatalogFixtures.cdServiceInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdServiceInput input =
                GitLabCdServiceInputBuilder.builder().name("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdServiceInput input = GitLabCdServiceInputBuilder.builder()
                .name("x")
                .description("x")
                .artifactSources(List.of(GitLabCdArtifactSourceInputBuilder.builder()
                        .name("x")
                        .sourceRef("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("artifactSources", List.of(Map.ofEntries(entry("name", "x"), entry("sourceRef", "x")))));
    }
}
