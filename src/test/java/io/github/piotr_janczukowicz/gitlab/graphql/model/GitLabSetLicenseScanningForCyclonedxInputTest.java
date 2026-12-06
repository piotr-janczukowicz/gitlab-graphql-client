package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetLicenseScanningForCyclonedxInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabSetLicenseScanningForCyclonedxInputBuilder builder =
                GitLabSetLicenseScanningForCyclonedxInputBuilder.builder(
                                ModelCatalogFixtures.setLicenseScanningForCyclonedxInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnableIsNull() {
        final GitLabSetLicenseScanningForCyclonedxInputBuilder builder =
                GitLabSetLicenseScanningForCyclonedxInputBuilder.builder(
                                ModelCatalogFixtures.setLicenseScanningForCyclonedxInput())
                        .enable(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enable");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetLicenseScanningForCyclonedxInput input =
                GitLabSetLicenseScanningForCyclonedxInputBuilder.builder()
                        .projectPath("x")
                        .enable(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("enable", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetLicenseScanningForCyclonedxInput input =
                GitLabSetLicenseScanningForCyclonedxInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .enable(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("projectPath", "x"), entry("enable", true));
    }
}
