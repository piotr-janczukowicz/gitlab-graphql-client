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
class GitLabSetGroupValidityChecksInputTest {

    @Test
    void constructor_shouldRefuseNull_whenValidityChecksEnabledIsNull() {
        final GitLabSetGroupValidityChecksInputBuilder builder = GitLabSetGroupValidityChecksInputBuilder.builder(
                        ModelCatalogFixtures.setGroupValidityChecksInput())
                .validityChecksEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("validityChecksEnabled");
    }

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabSetGroupValidityChecksInputBuilder builder = GitLabSetGroupValidityChecksInputBuilder.builder(
                        ModelCatalogFixtures.setGroupValidityChecksInput())
                .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetGroupValidityChecksInput input = GitLabSetGroupValidityChecksInputBuilder.builder()
                .validityChecksEnabled(true)
                .namespacePath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("validityChecksEnabled", true), entry("namespacePath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetGroupValidityChecksInput input = GitLabSetGroupValidityChecksInputBuilder.builder()
                .clientMutationId("x")
                .validityChecksEnabled(true)
                .namespacePath("x")
                .projectsToExclude(List.of(1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("validityChecksEnabled", true),
                        entry("namespacePath", "x"),
                        entry("projectsToExclude", List.of(1)));
    }
}
