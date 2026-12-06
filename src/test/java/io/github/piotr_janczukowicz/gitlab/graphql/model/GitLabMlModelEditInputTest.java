package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlModelEditInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMlModelEditInputBuilder builder = GitLabMlModelEditInputBuilder.builder(
                        ModelCatalogFixtures.mlModelEditInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabMlModelEditInputBuilder builder = GitLabMlModelEditInputBuilder.builder(
                        ModelCatalogFixtures.mlModelEditInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMlModelEditInput input = GitLabMlModelEditInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMlModelEditInput input = GitLabMlModelEditInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .modelId(1)
                .name("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("modelId", 1),
                        entry("name", "x"),
                        entry("description", "x"));
    }
}
