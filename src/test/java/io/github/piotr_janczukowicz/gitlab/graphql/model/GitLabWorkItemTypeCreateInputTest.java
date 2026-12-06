package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemTypeCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabWorkItemTypeCreateInputBuilder builder = GitLabWorkItemTypeCreateInputBuilder.builder(
                        ModelCatalogFixtures.workItemTypeCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenIconNameIsNull() {
        final GitLabWorkItemTypeCreateInputBuilder builder = GitLabWorkItemTypeCreateInputBuilder.builder(
                        ModelCatalogFixtures.workItemTypeCreateInput())
                .iconName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("iconName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemTypeCreateInput input = GitLabWorkItemTypeCreateInputBuilder.builder()
                .name("x")
                .iconName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("iconName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemTypeCreateInput input = GitLabWorkItemTypeCreateInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .iconName("x")
                .fullPath("x")
                .enabledByDefaultForNewNamespaces(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("iconName", "x"),
                        entry("fullPath", "x"),
                        entry("enabledByDefaultForNewNamespaces", true));
    }
}
