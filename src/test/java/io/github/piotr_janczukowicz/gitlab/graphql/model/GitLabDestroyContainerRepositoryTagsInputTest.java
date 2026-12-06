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
class GitLabDestroyContainerRepositoryTagsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabDestroyContainerRepositoryTagsInputBuilder builder =
                GitLabDestroyContainerRepositoryTagsInputBuilder.builder(
                                ModelCatalogFixtures.destroyContainerRepositoryTagsInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenTagNamesIsNull() {
        final GitLabDestroyContainerRepositoryTagsInputBuilder builder =
                GitLabDestroyContainerRepositoryTagsInputBuilder.builder(
                                ModelCatalogFixtures.destroyContainerRepositoryTagsInput())
                        .tagNames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tagNames");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDestroyContainerRepositoryTagsInput input =
                GitLabDestroyContainerRepositoryTagsInputBuilder.builder()
                        .id("x")
                        .tagNames(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("tagNames", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDestroyContainerRepositoryTagsInput input =
                GitLabDestroyContainerRepositoryTagsInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .tagNames(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("tagNames", List.of("x")));
    }
}
