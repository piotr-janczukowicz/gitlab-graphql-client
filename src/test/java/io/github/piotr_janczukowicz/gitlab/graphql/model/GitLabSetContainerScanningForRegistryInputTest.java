package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetContainerScanningForRegistryInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNamespacePathIsNull() {
        final GitLabSetContainerScanningForRegistryInputBuilder builder =
                GitLabSetContainerScanningForRegistryInputBuilder.builder(
                                ModelCatalogFixtures.setContainerScanningForRegistryInput())
                        .namespacePath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("namespacePath");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnableIsNull() {
        final GitLabSetContainerScanningForRegistryInputBuilder builder =
                GitLabSetContainerScanningForRegistryInputBuilder.builder(
                                ModelCatalogFixtures.setContainerScanningForRegistryInput())
                        .enable(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enable");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetContainerScanningForRegistryInput input =
                GitLabSetContainerScanningForRegistryInputBuilder.builder()
                        .namespacePath("x")
                        .enable(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("namespacePath", "x"), entry("enable", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetContainerScanningForRegistryInput input =
                GitLabSetContainerScanningForRegistryInputBuilder.builder()
                        .clientMutationId("x")
                        .namespacePath("x")
                        .enable(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("namespacePath", "x"), entry("enable", true));
    }
}
