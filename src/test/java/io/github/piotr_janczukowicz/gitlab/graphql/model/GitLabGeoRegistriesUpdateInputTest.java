package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoRegistriesUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRegistryIdIsNull() {
        final GitLabGeoRegistriesUpdateInputBuilder builder = GitLabGeoRegistriesUpdateInputBuilder.builder(
                        ModelCatalogFixtures.geoRegistriesUpdateInput())
                .registryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("registryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabGeoRegistriesUpdateInputBuilder builder = GitLabGeoRegistriesUpdateInputBuilder.builder(
                        ModelCatalogFixtures.geoRegistriesUpdateInput())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGeoRegistriesUpdateInput input = GitLabGeoRegistriesUpdateInputBuilder.builder()
                .registryId("x")
                .action(GitLabGeoRegistryAction.REVERIFY)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("registryId", "x"), entry("action", "REVERIFY"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGeoRegistriesUpdateInput input = GitLabGeoRegistriesUpdateInputBuilder.builder()
                .clientMutationId("x")
                .registryId("x")
                .action(GitLabGeoRegistryAction.REVERIFY)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("registryId", "x"), entry("action", "REVERIFY"));
    }
}
