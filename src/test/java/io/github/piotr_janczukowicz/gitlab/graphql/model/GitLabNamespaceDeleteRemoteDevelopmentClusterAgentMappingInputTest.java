package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenClusterAgentIdIsNull() {
        final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder builder =
                GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder.builder(
                                ModelCatalogFixtures.namespaceDeleteRemoteDevelopmentClusterAgentMappingInput())
                        .clusterAgentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clusterAgentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespaceIdIsNull() {
        final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder builder =
                GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder.builder(
                                ModelCatalogFixtures.namespaceDeleteRemoteDevelopmentClusterAgentMappingInput())
                        .namespaceId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespaceId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput input =
                GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder.builder()
                        .clusterAgentId("x")
                        .namespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clusterAgentId", "x"), entry("namespaceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInput input =
                GitLabNamespaceDeleteRemoteDevelopmentClusterAgentMappingInputBuilder.builder()
                        .clientMutationId("x")
                        .clusterAgentId("x")
                        .namespaceId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("clusterAgentId", "x"), entry("namespaceId", "x"));
    }
}
