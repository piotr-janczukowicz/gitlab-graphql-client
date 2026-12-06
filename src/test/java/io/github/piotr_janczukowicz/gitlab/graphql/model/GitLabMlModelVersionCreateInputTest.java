package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlModelVersionCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMlModelVersionCreateInputBuilder builder = GitLabMlModelVersionCreateInputBuilder.builder(
                        ModelCatalogFixtures.mlModelVersionCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenModelIdIsNull() {
        final GitLabMlModelVersionCreateInputBuilder builder = GitLabMlModelVersionCreateInputBuilder.builder(
                        ModelCatalogFixtures.mlModelVersionCreateInput())
                .modelId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("modelId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMlModelVersionCreateInput input = GitLabMlModelVersionCreateInputBuilder.builder()
                .projectPath("x")
                .modelId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("modelId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMlModelVersionCreateInput input = GitLabMlModelVersionCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .modelId("x")
                .version("x")
                .description("x")
                .candidateId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("modelId", "x"),
                        entry("version", "x"),
                        entry("description", "x"),
                        entry("candidateId", "x"));
    }
}
