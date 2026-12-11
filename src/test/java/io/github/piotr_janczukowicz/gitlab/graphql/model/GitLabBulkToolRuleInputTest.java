package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBulkToolRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenToolIdIsNull() {
        final GitLabBulkToolRuleInputBuilder builder = GitLabBulkToolRuleInputBuilder.builder(
                        ModelCatalogFixtures.bulkToolRuleInput())
                .toolId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("toolId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabBulkToolRuleInput input =
                GitLabBulkToolRuleInputBuilder.builder().toolId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("toolId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabBulkToolRuleInput input = GitLabBulkToolRuleInputBuilder.builder()
                .toolId("x")
                .webAccess(GitLabAiToolPermission.ALLOW)
                .localAccess(GitLabAiToolPermission.ALLOW)
                .backgroundAccess(GitLabAiBackgroundToolPermission.ALLOW)
                .externalSurfaceAccess(GitLabAiToolPermission.ALLOW)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("toolId", "x"),
                        entry("webAccess", "ALLOW"),
                        entry("localAccess", "ALLOW"),
                        entry("backgroundAccess", "ALLOW"),
                        entry("externalSurfaceAccess", "ALLOW"));
    }
}
