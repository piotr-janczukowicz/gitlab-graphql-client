package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabImportSourceUserReassignInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabImportSourceUserReassignInputBuilder builder = GitLabImportSourceUserReassignInputBuilder.builder(
                        ModelCatalogFixtures.importSourceUserReassignInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenAssigneeUserIdIsNull() {
        final GitLabImportSourceUserReassignInputBuilder builder = GitLabImportSourceUserReassignInputBuilder.builder(
                        ModelCatalogFixtures.importSourceUserReassignInput())
                .assigneeUserId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("assigneeUserId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabImportSourceUserReassignInput input = GitLabImportSourceUserReassignInputBuilder.builder()
                .id("x")
                .assigneeUserId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("assigneeUserId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabImportSourceUserReassignInput input = GitLabImportSourceUserReassignInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .assigneeUserId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("assigneeUserId", "x"));
    }
}
