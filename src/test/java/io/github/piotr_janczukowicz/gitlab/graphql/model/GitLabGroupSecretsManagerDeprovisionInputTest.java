package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupSecretsManagerDeprovisionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabGroupSecretsManagerDeprovisionInputBuilder builder =
                GitLabGroupSecretsManagerDeprovisionInputBuilder.builder(
                                ModelCatalogFixtures.groupSecretsManagerDeprovisionInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGroupSecretsManagerDeprovisionInput input =
                GitLabGroupSecretsManagerDeprovisionInputBuilder.builder()
                        .groupPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGroupSecretsManagerDeprovisionInput input =
                GitLabGroupSecretsManagerDeprovisionInputBuilder.builder()
                        .clientMutationId("x")
                        .groupPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("groupPath", "x"));
    }
}
