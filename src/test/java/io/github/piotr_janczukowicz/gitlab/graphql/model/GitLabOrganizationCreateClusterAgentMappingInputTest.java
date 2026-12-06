package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationCreateClusterAgentMappingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenClusterAgentIdIsNull() {
        final GitLabOrganizationCreateClusterAgentMappingInputBuilder builder =
                GitLabOrganizationCreateClusterAgentMappingInputBuilder.builder(
                                ModelCatalogFixtures.organizationCreateClusterAgentMappingInput())
                        .clusterAgentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clusterAgentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitLabOrganizationCreateClusterAgentMappingInputBuilder builder =
                GitLabOrganizationCreateClusterAgentMappingInputBuilder.builder(
                                ModelCatalogFixtures.organizationCreateClusterAgentMappingInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrganizationCreateClusterAgentMappingInput input =
                GitLabOrganizationCreateClusterAgentMappingInputBuilder.builder()
                        .clusterAgentId("x")
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clusterAgentId", "x"), entry("organizationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrganizationCreateClusterAgentMappingInput input =
                GitLabOrganizationCreateClusterAgentMappingInputBuilder.builder()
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
