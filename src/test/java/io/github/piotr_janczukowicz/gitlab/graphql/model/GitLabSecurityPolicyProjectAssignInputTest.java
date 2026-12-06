package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityPolicyProjectAssignInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSecurityPolicyProjectIdIsNull() {
        final GitLabSecurityPolicyProjectAssignInputBuilder builder =
                GitLabSecurityPolicyProjectAssignInputBuilder.builder(
                                ModelCatalogFixtures.securityPolicyProjectAssignInput())
                        .securityPolicyProjectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("securityPolicyProjectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSecurityPolicyProjectAssignInput input = GitLabSecurityPolicyProjectAssignInputBuilder.builder()
                .securityPolicyProjectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("securityPolicyProjectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityPolicyProjectAssignInput input = GitLabSecurityPolicyProjectAssignInputBuilder.builder()
                .clientMutationId("x")
                .fullPath("x")
                .projectPath("x")
                .securityPolicyProjectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fullPath", "x"),
                        entry("projectPath", "x"),
                        entry("securityPolicyProjectId", "x"));
    }
}
