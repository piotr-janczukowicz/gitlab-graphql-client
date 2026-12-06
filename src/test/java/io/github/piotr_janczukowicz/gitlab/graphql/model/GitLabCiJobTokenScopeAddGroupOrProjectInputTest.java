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
class GitLabCiJobTokenScopeAddGroupOrProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder builder =
                GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder.builder(
                                ModelCatalogFixtures.ciJobTokenScopeAddGroupOrProjectInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetPathIsNull() {
        final GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder builder =
                GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder.builder(
                                ModelCatalogFixtures.ciJobTokenScopeAddGroupOrProjectInput())
                        .targetPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCiJobTokenScopeAddGroupOrProjectInput input =
                GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder.builder()
                        .projectPath("x")
                        .targetPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("targetPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCiJobTokenScopeAddGroupOrProjectInput input =
                GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .targetPath("x")
                        .defaultPermissions(true)
                        .jobTokenPolicies(List.of(GitLabCiJobTokenScopePolicies.READ_BADGES))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("targetPath", "x"),
                        entry("defaultPermissions", true),
                        entry("jobTokenPolicies", List.of("READ_BADGES")));
    }
}
