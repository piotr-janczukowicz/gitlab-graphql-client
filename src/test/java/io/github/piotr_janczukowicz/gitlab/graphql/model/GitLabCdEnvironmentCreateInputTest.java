package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabCdEnvironmentCreateInputTest {

    private static GitLabCdEnvironmentCreateInputBuilder valid() {
        return GitLabCdEnvironmentCreateInputBuilder.builder(ModelCatalogFixtures.cdEnvironmentCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("organizationId", valid().organizationId(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("tier", valid().tier(null)),
                Arguments.of("environmentDriverBinding", valid().environmentDriverBinding(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCdEnvironmentCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdEnvironmentCreateInput input = GitLabCdEnvironmentCreateInputBuilder.builder()
                .organizationId("x")
                .name("x")
                .tier(GitLabCdEnvironmentTier.DEVELOPMENT)
                .environmentDriverBinding(GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                        .driverRef("x")
                        .driverConfig(GitLabJson.of("text"))
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("organizationId", "x"),
                        entry("name", "x"),
                        entry("tier", "DEVELOPMENT"),
                        entry(
                                "environmentDriverBinding",
                                Map.ofEntries(entry("driverRef", "x"), entry("driverConfig", GitLabJson.of("text")))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdEnvironmentCreateInput input = GitLabCdEnvironmentCreateInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .name("x")
                .description("x")
                .tier(GitLabCdEnvironmentTier.DEVELOPMENT)
                .environmentDriverBinding(GitLabCdEnvironmentDriverBindingInputBuilder.builder()
                        .driverRef("x")
                        .driverConfig(GitLabJson.of("text"))
                        .build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("tier", "DEVELOPMENT"),
                        entry(
                                "environmentDriverBinding",
                                Map.ofEntries(entry("driverRef", "x"), entry("driverConfig", GitLabJson.of("text")))));
    }
}
