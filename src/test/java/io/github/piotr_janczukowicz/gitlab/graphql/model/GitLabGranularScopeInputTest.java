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
class GitLabGranularScopeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPermissionsIsNull() {
        final GitLabGranularScopeInputBuilder builder = GitLabGranularScopeInputBuilder.builder(
                        ModelCatalogFixtures.granularScopeInput())
                .permissions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permissions");
    }

    @Test
    void constructor_shouldRefuseNull_whenAccessIsNull() {
        final GitLabGranularScopeInputBuilder builder = GitLabGranularScopeInputBuilder.builder(
                        ModelCatalogFixtures.granularScopeInput())
                .access(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("access");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGranularScopeInput input = GitLabGranularScopeInputBuilder.builder()
                .permissions(List.of("x"))
                .access(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("permissions", List.of("x")), entry("access", "PERSONAL_PROJECTS"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGranularScopeInput input = GitLabGranularScopeInputBuilder.builder()
                .permissions(List.of("x"))
                .access(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS)
                .resourceIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("permissions", List.of("x")),
                        entry("access", "PERSONAL_PROJECTS"),
                        entry("resourceIds", List.of("x")));
    }
}
