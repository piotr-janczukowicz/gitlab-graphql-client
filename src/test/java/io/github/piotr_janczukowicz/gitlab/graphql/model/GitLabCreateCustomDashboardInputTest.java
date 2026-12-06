package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateCustomDashboardInputTest {

    @Test
    void constructor_shouldRefuseNull_whenConfigIsNull() {
        final GitLabCreateCustomDashboardInputBuilder builder = GitLabCreateCustomDashboardInputBuilder.builder(
                        ModelCatalogFixtures.createCustomDashboardInput())
                .config(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("config");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateCustomDashboardInput input = GitLabCreateCustomDashboardInputBuilder.builder()
                .config(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("config", GitLabJson.of("text")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateCustomDashboardInput input = GitLabCreateCustomDashboardInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .name("x")
                .description("x")
                .config(GitLabJson.of("text"))
                .namespaceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("config", GitLabJson.of("text")),
                        entry("namespaceId", "x"));
    }
}
