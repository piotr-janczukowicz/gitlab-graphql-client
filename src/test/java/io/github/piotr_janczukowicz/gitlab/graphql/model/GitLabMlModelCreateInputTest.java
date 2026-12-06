package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlModelCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabMlModelCreateInputBuilder builder = GitLabMlModelCreateInputBuilder.builder(
                        ModelCatalogFixtures.mlModelCreateInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabMlModelCreateInputBuilder builder = GitLabMlModelCreateInputBuilder.builder(
                        ModelCatalogFixtures.mlModelCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMlModelCreateInput input = GitLabMlModelCreateInputBuilder.builder()
                .projectPath("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMlModelCreateInput input = GitLabMlModelCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .name("x")
                .description("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("name", "x"),
                        entry("description", "x"));
    }
}
