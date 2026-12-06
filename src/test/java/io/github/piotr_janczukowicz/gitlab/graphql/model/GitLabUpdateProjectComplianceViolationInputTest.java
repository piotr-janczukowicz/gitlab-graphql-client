package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateProjectComplianceViolationInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateProjectComplianceViolationInputBuilder builder =
                GitLabUpdateProjectComplianceViolationInputBuilder.builder(
                                ModelCatalogFixtures.updateProjectComplianceViolationInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabUpdateProjectComplianceViolationInputBuilder builder =
                GitLabUpdateProjectComplianceViolationInputBuilder.builder(
                                ModelCatalogFixtures.updateProjectComplianceViolationInput())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateProjectComplianceViolationInput input =
                GitLabUpdateProjectComplianceViolationInputBuilder.builder()
                        .id("x")
                        .status(GitLabComplianceViolationStatus.DETECTED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("status", "DETECTED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateProjectComplianceViolationInput input =
                GitLabUpdateProjectComplianceViolationInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .status(GitLabComplianceViolationStatus.DETECTED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("status", "DETECTED"));
    }
}
