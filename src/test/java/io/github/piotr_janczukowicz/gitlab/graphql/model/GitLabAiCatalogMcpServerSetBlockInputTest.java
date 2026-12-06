package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiCatalogMcpServerSetBlockInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabAiCatalogMcpServerSetBlockInputBuilder builder =
                GitLabAiCatalogMcpServerSetBlockInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogMcpServerSetBlockInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenBlockedIsNull() {
        final GitLabAiCatalogMcpServerSetBlockInputBuilder builder =
                GitLabAiCatalogMcpServerSetBlockInputBuilder.builder(
                                ModelCatalogFixtures.aiCatalogMcpServerSetBlockInput())
                        .blocked(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("blocked");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAiCatalogMcpServerSetBlockInput input = GitLabAiCatalogMcpServerSetBlockInputBuilder.builder()
                .id("x")
                .blocked(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("blocked", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAiCatalogMcpServerSetBlockInput input = GitLabAiCatalogMcpServerSetBlockInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .groupFullPath("x")
                .projectFullPath("x")
                .blocked(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("groupFullPath", "x"),
                        entry("projectFullPath", "x"),
                        entry("blocked", true));
    }
}
