package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabIntegrationExclusionDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIntegrationNameIsNull() {
        final GitLabIntegrationExclusionDeleteInputBuilder builder =
                GitLabIntegrationExclusionDeleteInputBuilder.builder(
                                ModelCatalogFixtures.integrationExclusionDeleteInput())
                        .integrationName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("integrationName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabIntegrationExclusionDeleteInput input = GitLabIntegrationExclusionDeleteInputBuilder.builder()
                .integrationName(GitLabIntegrationType.BEYOND_IDENTITY)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("integrationName", "BEYOND_IDENTITY"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabIntegrationExclusionDeleteInput input = GitLabIntegrationExclusionDeleteInputBuilder.builder()
                .clientMutationId("x")
                .integrationName(GitLabIntegrationType.BEYOND_IDENTITY)
                .projectIds(List.of("x"))
                .groupIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("integrationName", "BEYOND_IDENTITY"),
                        entry("projectIds", List.of("x")),
                        entry("groupIds", List.of("x")));
    }
}
