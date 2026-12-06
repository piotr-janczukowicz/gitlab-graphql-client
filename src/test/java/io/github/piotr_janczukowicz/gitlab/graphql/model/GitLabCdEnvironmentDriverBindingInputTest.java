package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdEnvironmentDriverBindingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenDriverRefIsNull() {
        final GitLabCdEnvironmentDriverBindingInputBuilder builder =
                GitLabCdEnvironmentDriverBindingInputBuilder.builder(
                                ModelCatalogFixtures.cdEnvironmentDriverBindingInput())
                        .driverRef(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("driverRef");
    }

    @Test
    void constructor_shouldRefuseNull_whenDriverConfigIsNull() {
        final GitLabCdEnvironmentDriverBindingInputBuilder builder =
                GitLabCdEnvironmentDriverBindingInputBuilder.builder(
                                ModelCatalogFixtures.cdEnvironmentDriverBindingInput())
                        .driverConfig(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("driverConfig");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdEnvironmentDriverBindingInput input = GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                .driverRef("x")
                .driverConfig(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("driverRef", "x"), entry("driverConfig", GitLabJson.of("text")));
    }
}
