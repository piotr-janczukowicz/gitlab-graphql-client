package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRunnersRegistrationTokenResetInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitLabRunnersRegistrationTokenResetInputBuilder builder =
                GitLabRunnersRegistrationTokenResetInputBuilder.builder(
                                ModelCatalogFixtures.runnersRegistrationTokenResetInput())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabRunnersRegistrationTokenResetInput input = GitLabRunnersRegistrationTokenResetInputBuilder.builder()
                .type(GitLabCiRunnerType.INSTANCE_TYPE)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("type", "INSTANCE_TYPE"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabRunnersRegistrationTokenResetInput input = GitLabRunnersRegistrationTokenResetInputBuilder.builder()
                .clientMutationId("x")
                .type(GitLabCiRunnerType.INSTANCE_TYPE)
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("type", "INSTANCE_TYPE"), entry("id", "x"));
    }
}
