package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerVirtualRegistryUpstreamDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUpstreamIdIsNull() {
        final GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder builder =
                GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder.builder(
                                ModelCatalogFixtures.containerVirtualRegistryUpstreamDeleteInput())
                        .upstreamId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("upstreamId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabContainerVirtualRegistryUpstreamDeleteInput input =
                GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder.builder()
                        .upstreamId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("upstreamId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabContainerVirtualRegistryUpstreamDeleteInput input =
                GitLabContainerVirtualRegistryUpstreamDeleteInputBuilder.builder()
                        .clientMutationId("x")
                        .upstreamId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("upstreamId", "x"));
    }
}
