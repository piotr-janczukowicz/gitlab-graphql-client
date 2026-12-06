package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationDeleteClusterAgentMappingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenClusterAgentIdIsNull() {
        final GitLabOrganizationDeleteClusterAgentMappingInputBuilder builder =
                GitLabOrganizationDeleteClusterAgentMappingInputBuilder.builder(
                                ModelCatalogFixtures.organizationDeleteClusterAgentMappingInput())
                        .clusterAgentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clusterAgentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitLabOrganizationDeleteClusterAgentMappingInputBuilder builder =
                GitLabOrganizationDeleteClusterAgentMappingInputBuilder.builder(
                                ModelCatalogFixtures.organizationDeleteClusterAgentMappingInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrganizationDeleteClusterAgentMappingInput input =
                GitLabOrganizationDeleteClusterAgentMappingInputBuilder.builder()
                        .clusterAgentId("x")
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clusterAgentId", "x"), entry("organizationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrganizationDeleteClusterAgentMappingInput input =
                GitLabOrganizationDeleteClusterAgentMappingInputBuilder.builder()
                        .clientMutationId("x")
                        .clusterAgentId("x")
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("clusterAgentId", "x"), entry("organizationId", "x"));
    }
}
