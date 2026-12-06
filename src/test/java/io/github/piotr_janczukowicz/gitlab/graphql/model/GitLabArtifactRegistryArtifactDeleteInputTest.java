package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryArtifactDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabArtifactRegistryArtifactDeleteInputBuilder builder =
                GitLabArtifactRegistryArtifactDeleteInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryArtifactDeleteInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabArtifactRegistryArtifactDeleteInputBuilder builder =
                GitLabArtifactRegistryArtifactDeleteInputBuilder.builder(
                                ModelCatalogFixtures.artifactRegistryArtifactDeleteInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactRegistryArtifactDeleteInput input =
                GitLabArtifactRegistryArtifactDeleteInputBuilder.builder()
                        .name("x")
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactRegistryArtifactDeleteInput input =
                GitLabArtifactRegistryArtifactDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("name", "x"), entry("id", "x"));
    }
}
