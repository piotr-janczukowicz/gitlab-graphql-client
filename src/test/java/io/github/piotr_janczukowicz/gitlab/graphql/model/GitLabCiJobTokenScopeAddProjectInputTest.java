package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobTokenScopeAddProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCiJobTokenScopeAddProjectInputBuilder builder = GitLabCiJobTokenScopeAddProjectInputBuilder.builder(
                        ModelCatalogFixtures.ciJobTokenScopeAddProjectInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetProjectPathIsNull() {
        final GitLabCiJobTokenScopeAddProjectInputBuilder builder = GitLabCiJobTokenScopeAddProjectInputBuilder.builder(
                        ModelCatalogFixtures.ciJobTokenScopeAddProjectInput())
                .targetProjectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetProjectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiJobTokenScopeAddProjectInput input = GitLabCiJobTokenScopeAddProjectInputBuilder.builder()
                .projectPath("x")
                .targetProjectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("targetProjectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiJobTokenScopeAddProjectInput input = GitLabCiJobTokenScopeAddProjectInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .targetProjectPath("x")
                .direction(GitLabCiJobTokenScopeDirection.OUTBOUND)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("targetProjectPath", "x"),
                        entry("direction", "OUTBOUND"));
    }
}
