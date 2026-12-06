package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateIterationInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabUpdateIterationInputBuilder builder = GitLabUpdateIterationInputBuilder.builder(
                        ModelCatalogFixtures.updateIterationInput())
                .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateIterationInputBuilder builder = GitLabUpdateIterationInputBuilder.builder(
                        ModelCatalogFixtures.updateIterationInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateIterationInput input = GitLabUpdateIterationInputBuilder.builder()
                .groupPath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateIterationInput input = GitLabUpdateIterationInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .id("x")
                .title("x")
                .description("x")
                .startDate("x")
                .dueDate("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("id", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("startDate", "x"),
                        entry("dueDate", "x"));
    }
}
