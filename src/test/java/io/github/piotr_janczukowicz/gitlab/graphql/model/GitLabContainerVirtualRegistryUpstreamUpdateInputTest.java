package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerVirtualRegistryUpstreamUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPositionIsNull() {
        final GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder builder =
                GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryUpstreamUpdateInput())
                        .position(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("position");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder builder =
                GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryUpstreamUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabContainerVirtualRegistryUpstreamUpdateInput input =
                GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder.builder()
                        .position(1)
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("position", 1), entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabContainerVirtualRegistryUpstreamUpdateInput input =
                GitLabContainerVirtualRegistryUpstreamUpdateInputBuilder.builder()
                        .clientMutationId("x")
                        .position(1)
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("position", 1), entry("id", "x"));
    }
}
