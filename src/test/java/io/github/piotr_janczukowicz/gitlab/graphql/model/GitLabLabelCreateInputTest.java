package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLabelCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitLabLabelCreateInputBuilder builder = GitLabLabelCreateInputBuilder.builder(
                        ModelCatalogFixtures.labelCreateInput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabLabelCreateInput input =
                GitLabLabelCreateInputBuilder.builder().title("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabLabelCreateInput input = GitLabLabelCreateInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .groupPath("x")
                .title("x")
                .description("x")
                .color("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("groupPath", "x"),
                        entry("title", "x"),
                        entry("description", "x"),
                        entry("color", "x"));
    }
}
