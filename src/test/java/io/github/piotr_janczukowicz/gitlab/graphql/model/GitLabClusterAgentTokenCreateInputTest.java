package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabClusterAgentTokenCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenClusterAgentIdIsNull() {
        final GitLabClusterAgentTokenCreateInputBuilder builder = GitLabClusterAgentTokenCreateInputBuilder.builder(
                        ModelCatalogFixtures.clusterAgentTokenCreateInput())
                .clusterAgentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clusterAgentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabClusterAgentTokenCreateInputBuilder builder = GitLabClusterAgentTokenCreateInputBuilder.builder(
                        ModelCatalogFixtures.clusterAgentTokenCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabClusterAgentTokenCreateInput input = GitLabClusterAgentTokenCreateInputBuilder.builder()
                .clusterAgentId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clusterAgentId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabClusterAgentTokenCreateInput input = GitLabClusterAgentTokenCreateInputBuilder.builder()
                .clientMutationId("x")
                .clusterAgentId("x")
                .description("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("clusterAgentId", "x"),
                        entry("description", "x"),
                        entry("name", "x"));
    }
}
