package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPersonalAccessTokenCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabPersonalAccessTokenCreateInputBuilder builder = GitLabPersonalAccessTokenCreateInputBuilder.builder(
                        ModelCatalogFixtures.personalAccessTokenCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenGranularScopesIsNull() {
        final GitLabPersonalAccessTokenCreateInputBuilder builder = GitLabPersonalAccessTokenCreateInputBuilder.builder(
                        ModelCatalogFixtures.personalAccessTokenCreateInput())
                .granularScopes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("granularScopes");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabPersonalAccessTokenCreateInput input = GitLabPersonalAccessTokenCreateInputBuilder.builder()
                .name("x")
                .granularScopes(List.of(GitLabGranularScopeInputBuilder.builder()
                        .permissions(List.of("x"))
                        .access(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry(
                                "granularScopes",
                                List.of(Map.ofEntries(
                                        entry("permissions", List.of("x")), entry("access", "PERSONAL_PROJECTS")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPersonalAccessTokenCreateInput input = GitLabPersonalAccessTokenCreateInputBuilder.builder()
                .clientMutationId("x")
                .name("x")
                .description("x")
                .expiresAt(LocalDate.of(2024, 5, 1))
                .sudo(true)
                .granularScopes(List.of(GitLabGranularScopeInputBuilder.builder()
                        .permissions(List.of("x"))
                        .access(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS)
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("expiresAt", "2024-05-01"),
                        entry("sudo", true),
                        entry(
                                "granularScopes",
                                List.of(Map.ofEntries(
                                        entry("permissions", List.of("x")), entry("access", "PERSONAL_PROJECTS")))));
    }
}
