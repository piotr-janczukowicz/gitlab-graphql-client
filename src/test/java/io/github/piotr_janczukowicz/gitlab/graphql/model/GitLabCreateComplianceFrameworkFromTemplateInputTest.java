package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateComplianceFrameworkFromTemplateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabCreateComplianceFrameworkFromTemplateInputBuilder builder =
                GitLabCreateComplianceFrameworkFromTemplateInputBuilder.builder(
                                ModelCatalogFixtures.createComplianceFrameworkFromTemplateInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTemplateIdIsNull() {
        final GitLabCreateComplianceFrameworkFromTemplateInputBuilder builder =
                GitLabCreateComplianceFrameworkFromTemplateInputBuilder.builder(
                                ModelCatalogFixtures.createComplianceFrameworkFromTemplateInput())
                        .templateId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("templateId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateComplianceFrameworkFromTemplateInput input =
                GitLabCreateComplianceFrameworkFromTemplateInputBuilder.builder()
                        .namespacePath("x")
                        .templateId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"), entry("templateId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateComplianceFrameworkFromTemplateInput input =
                GitLabCreateComplianceFrameworkFromTemplateInputBuilder.builder()
                        .clientMutationId("x")
                        .namespacePath("x")
                        .templateId("x")
                        .name("x")
                        .description("x")
                        .color("x")
                        .isDefault(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("templateId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("color", "x"),
                        entry("default", true));
    }
}
