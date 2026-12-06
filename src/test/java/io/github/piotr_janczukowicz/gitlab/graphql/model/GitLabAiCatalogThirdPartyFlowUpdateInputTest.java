package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogThirdPartyFlowUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiCatalogThirdPartyFlowUpdateInputBuilder builder =
                GitLabAiCatalogThirdPartyFlowUpdateInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogThirdPartyFlowUpdateInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogThirdPartyFlowUpdateInput input = GitLabAiCatalogThirdPartyFlowUpdateInputBuilder.builder()
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogThirdPartyFlowUpdateInput input = GitLabAiCatalogThirdPartyFlowUpdateInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .description("x")
                .name("x")
                .isPublic(true)
                .visibility(GitLabAiCatalogItemVisibility.PRIVATE)
                .release(true)
                .definition("x")
                .versionBump(GitLabAiCatalogVersionBump.MAJOR)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry("public", true),
                        entry("visibility", "PRIVATE"),
                        entry("release", true),
                        entry("definition", "x"),
                        entry("versionBump", "MAJOR"));
    }
}
