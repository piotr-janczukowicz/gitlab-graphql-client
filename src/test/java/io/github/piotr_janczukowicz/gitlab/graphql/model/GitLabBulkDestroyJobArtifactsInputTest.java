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
class GitLabBulkDestroyJobArtifactsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdsIsNull() {
        final GitLabBulkDestroyJobArtifactsInputBuilder builder = GitLabBulkDestroyJobArtifactsInputBuilder.builder(
                        ModelCatalogFixtures.bulkDestroyJobArtifactsInput())
                .ids(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ids");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final GitLabBulkDestroyJobArtifactsInputBuilder builder = GitLabBulkDestroyJobArtifactsInputBuilder.builder(
                        ModelCatalogFixtures.bulkDestroyJobArtifactsInput())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBulkDestroyJobArtifactsInput input = GitLabBulkDestroyJobArtifactsInputBuilder.builder()
                .ids(List.of("x"))
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ids", List.of("x")), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBulkDestroyJobArtifactsInput input = GitLabBulkDestroyJobArtifactsInputBuilder.builder()
                .clientMutationId("x")
                .ids(List.of("x"))
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("ids", List.of("x")), entry("projectId", "x"));
    }
}
