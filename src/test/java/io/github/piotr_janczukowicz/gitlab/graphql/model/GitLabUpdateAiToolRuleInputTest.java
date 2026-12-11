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
class GitLabUpdateAiToolRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFullPathIsNull() {
        final GitLabUpdateAiToolRuleInputBuilder builder = GitLabUpdateAiToolRuleInputBuilder.builder(
                        ModelCatalogFixtures.updateAiToolRuleInput())
                .fullPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenToolIdIsNull() {
        final GitLabUpdateAiToolRuleInputBuilder builder = GitLabUpdateAiToolRuleInputBuilder.builder(
                        ModelCatalogFixtures.updateAiToolRuleInput())
                .toolId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("toolId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateAiToolRuleInput input = GitLabUpdateAiToolRuleInputBuilder.builder()
                .fullPath("x")
                .toolId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fullPath", "x"), entry("toolId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateAiToolRuleInput input = GitLabUpdateAiToolRuleInputBuilder.builder()
                .clientMutationId("x")
                .backgroundAccess(GitLabAiBackgroundToolPermission.ALLOW)
                .externalSurfaceAccess(GitLabAiToolPermission.ALLOW)
                .fullPath("x")
                .localAccess(GitLabAiToolPermission.ALLOW)
                .projectPath("x")
                .toolId("x")
                .unsetAccessTypes(List.of(GitLabAiToolAccessType.WEB_ACCESS))
                .webAccess(GitLabAiToolPermission.ALLOW)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("backgroundAccess", "ALLOW"),
                        entry("externalSurfaceAccess", "ALLOW"),
                        entry("fullPath", "x"),
                        entry("localAccess", "ALLOW"),
                        entry("projectPath", "x"),
                        entry("toolId", "x"),
                        entry("unsetAccessTypes", List.of("WEB_ACCESS")),
                        entry("webAccess", "ALLOW"));
    }
}
