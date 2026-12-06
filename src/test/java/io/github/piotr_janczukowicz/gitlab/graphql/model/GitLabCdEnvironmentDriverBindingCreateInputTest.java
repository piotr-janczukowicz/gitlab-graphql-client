package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdEnvironmentDriverBindingCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIdIsNull() {
        final GitLabCdEnvironmentDriverBindingCreateInputBuilder builder =
                GitLabCdEnvironmentDriverBindingCreateInputBuilder.builder(
                                ModelCatalogFixtures.cdEnvironmentDriverBindingCreateInput())
                        .environmentId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentId");
    }

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentDriverBindingIsNull() {
        final GitLabCdEnvironmentDriverBindingCreateInputBuilder builder =
                GitLabCdEnvironmentDriverBindingCreateInputBuilder.builder(
                                ModelCatalogFixtures.cdEnvironmentDriverBindingCreateInput())
                        .environmentDriverBinding(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentDriverBinding");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdEnvironmentDriverBindingCreateInput input =
                GitLabCdEnvironmentDriverBindingCreateInputBuilder.builder()
                        .environmentId("x")
                        .environmentDriverBinding(GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                                .driverRef("x")
                                .driverConfig(GitLabJson.of("text"))
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("environmentId", "x"),
                        entry(
                                "environmentDriverBinding",
                                Map.ofEntries(entry("driverRef", "x"), entry("driverConfig", GitLabJson.of("text")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdEnvironmentDriverBindingCreateInput input =
                GitLabCdEnvironmentDriverBindingCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .environmentId("x")
                        .environmentDriverBinding(GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                                .driverRef("x")
                                .driverConfig(GitLabJson.of("text"))
                                .build())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("environmentId", "x"),
                        entry(
                                "environmentDriverBinding",
                                Map.ofEntries(entry("driverRef", "x"), entry("driverConfig", GitLabJson.of("text")))));
    }
}
