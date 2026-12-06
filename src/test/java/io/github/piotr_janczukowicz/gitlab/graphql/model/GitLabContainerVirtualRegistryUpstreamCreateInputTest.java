package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerVirtualRegistryUpstreamCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRegistryIdIsNull() {
        final GitLabContainerVirtualRegistryUpstreamCreateInputBuilder builder =
                GitLabContainerVirtualRegistryUpstreamCreateInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryUpstreamCreateInput())
                        .registryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("registryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenUpstreamIdIsNull() {
        final GitLabContainerVirtualRegistryUpstreamCreateInputBuilder builder =
                GitLabContainerVirtualRegistryUpstreamCreateInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryUpstreamCreateInput())
                        .upstreamId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("upstreamId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabContainerVirtualRegistryUpstreamCreateInput input =
                GitLabContainerVirtualRegistryUpstreamCreateInputBuilder.builder()
                        .registryId("x")
                        .upstreamId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("registryId", "x"), entry("upstreamId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabContainerVirtualRegistryUpstreamCreateInput input =
                GitLabContainerVirtualRegistryUpstreamCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .registryId("x")
                        .upstreamId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("registryId", "x"), entry("upstreamId", "x"));
    }
}
