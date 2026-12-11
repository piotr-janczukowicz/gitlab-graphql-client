package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralRepositoryArtifactsDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder builder =
                GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder.builder(
                                ModelCatalogFixtures.artifactCentralRepositoryArtifactsDeleteInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabArtifactCentralRepositoryArtifactsDeleteInput input =
                GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder.builder()
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabArtifactCentralRepositoryArtifactsDeleteInput input =
                GitLabArtifactCentralRepositoryArtifactsDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("name", "x"));
    }
}
