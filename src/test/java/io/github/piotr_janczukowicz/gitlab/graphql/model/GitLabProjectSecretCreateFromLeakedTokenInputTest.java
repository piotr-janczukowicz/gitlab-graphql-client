package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretCreateFromLeakedTokenInputTest {

    @Test
    void constructor_shouldRefuseNull_whenVulnerabilityIdIsNull() {
        final GitLabProjectSecretCreateFromLeakedTokenInputBuilder builder =
                GitLabProjectSecretCreateFromLeakedTokenInputBuilder.builder(
                                ModelCatalogFixtures.projectSecretCreateFromLeakedTokenInput())
                        .vulnerabilityId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vulnerabilityId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectSecretCreateFromLeakedTokenInputBuilder builder =
                GitLabProjectSecretCreateFromLeakedTokenInputBuilder.builder(
                                ModelCatalogFixtures.projectSecretCreateFromLeakedTokenInput())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSecretCreateFromLeakedTokenInput input =
                GitLabProjectSecretCreateFromLeakedTokenInputBuilder.builder()
                        .vulnerabilityId("x")
                        .name("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("vulnerabilityId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSecretCreateFromLeakedTokenInput input =
                GitLabProjectSecretCreateFromLeakedTokenInputBuilder.builder()
                        .clientMutationId("x")
                        .vulnerabilityId("x")
                        .name("x")
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("vulnerabilityId", "x"),
                        entry("name", "x"),
                        entry("description", "x"));
    }
}
