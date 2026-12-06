package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLifecycleDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabLifecycleDeleteInputBuilder builder = GitLabLifecycleDeleteInputBuilder.builder(
                        ModelCatalogFixtures.lifecycleDeleteInput())
                .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabLifecycleDeleteInputBuilder builder = GitLabLifecycleDeleteInputBuilder.builder(
                        ModelCatalogFixtures.lifecycleDeleteInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabLifecycleDeleteInput input = GitLabLifecycleDeleteInputBuilder.builder()
                .namespacePath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabLifecycleDeleteInput input = GitLabLifecycleDeleteInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("namespacePath", "x"), entry("id", "x"));
    }
}
