package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerVirtualRegistryCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabContainerVirtualRegistryCreateInputBuilder builder =
                GitLabContainerVirtualRegistryCreateInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryCreateInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabContainerVirtualRegistryCreateInputBuilder builder =
                GitLabContainerVirtualRegistryCreateInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryCreateInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabContainerVirtualRegistryCreateInput input =
                GitLabContainerVirtualRegistryCreateInputBuilder.builder()
                        .groupPath("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabContainerVirtualRegistryCreateInput input =
                GitLabContainerVirtualRegistryCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .groupPath("x")
                        .name("x")
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupPath", "x"),
                        entry("name", "x"),
                        entry("description", "x"));
    }
}
