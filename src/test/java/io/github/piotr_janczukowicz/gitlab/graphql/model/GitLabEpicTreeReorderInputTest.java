package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabEpicTreeReorderInputTest {

    @Test
    void constructor_shouldRefuseNull_whenBaseEpicIdIsNull() {
        final GitLabEpicTreeReorderInputBuilder builder = GitLabEpicTreeReorderInputBuilder.builder(
                        ModelCatalogFixtures.epicTreeReorderInput())
                .baseEpicId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("baseEpicId");
    }

    @Test
    void constructor_shouldRefuseNull_whenMovedIsNull() {
        final GitLabEpicTreeReorderInputBuilder builder = GitLabEpicTreeReorderInputBuilder.builder(
                        ModelCatalogFixtures.epicTreeReorderInput())
                .moved(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("moved");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabEpicTreeReorderInput input = GitLabEpicTreeReorderInputBuilder.builder()
                .baseEpicId("x")
                .moved(GitLabEpicTreeNodeFieldsInputTypeBuilder.builder()
                        .id("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("baseEpicId", "x"), entry("moved", Map.ofEntries(entry("id", "x"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabEpicTreeReorderInput input = GitLabEpicTreeReorderInputBuilder.builder()
                .clientMutationId("x")
                .baseEpicId("x")
                .moved(GitLabEpicTreeNodeFieldsInputTypeBuilder.builder()
                        .id("x")
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("baseEpicId", "x"),
                        entry("moved", Map.ofEntries(entry("id", "x"))));
    }
}
