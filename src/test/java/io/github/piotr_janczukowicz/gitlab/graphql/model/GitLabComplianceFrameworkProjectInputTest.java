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
class GitLabComplianceFrameworkProjectInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAddProjectsIsNull() {
        final GitLabComplianceFrameworkProjectInputBuilder builder =
                GitLabComplianceFrameworkProjectInputBuilder.builder(
                                ModelCatalogFixtures.complianceFrameworkProjectInput())
                        .addProjects(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("addProjects");
    }

    @Test
    void constructor_shouldRefuseNull_whenRemoveProjectsIsNull() {
        final GitLabComplianceFrameworkProjectInputBuilder builder =
                GitLabComplianceFrameworkProjectInputBuilder.builder(
                                ModelCatalogFixtures.complianceFrameworkProjectInput())
                        .removeProjects(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("removeProjects");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabComplianceFrameworkProjectInput input = GitLabComplianceFrameworkProjectInputBuilder.builder()
                .addProjects(List.of(1))
                .removeProjects(List.of(1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("addProjects", List.of(1)), entry("removeProjects", List.of(1)));
    }
}
