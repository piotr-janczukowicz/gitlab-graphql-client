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
class GitLabJiraImportStartInputTest {

    @Test
    void constructor_shouldRefuseNull_whenJiraProjectKeyIsNull() {
        final GitLabJiraImportStartInputBuilder builder = GitLabJiraImportStartInputBuilder.builder(
                        ModelCatalogFixtures.jiraImportStartInput())
                .jiraProjectKey(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jiraProjectKey");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabJiraImportStartInputBuilder builder = GitLabJiraImportStartInputBuilder.builder(
                        ModelCatalogFixtures.jiraImportStartInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabJiraImportStartInput input = GitLabJiraImportStartInputBuilder.builder()
                .jiraProjectKey("x")
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("jiraProjectKey", "x"), entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabJiraImportStartInput input = GitLabJiraImportStartInputBuilder.builder()
                .clientMutationId("x")
                .jiraProjectKey("x")
                .jiraProjectName("x")
                .projectPath("x")
                .usersMapping(List.of(GitLabJiraUsersMappingInputTypeBuilder.builder()
                        .jiraAccountId("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("jiraProjectKey", "x"),
                        entry("jiraProjectName", "x"),
                        entry("projectPath", "x"),
                        entry("usersMapping", List.of(Map.ofEntries(entry("jiraAccountId", "x")))));
    }
}
